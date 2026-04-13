package com.cloudstorage.manager;

import com.cloudstorage.dao.FileMetadataDAO;
import com.cloudstorage.models.CloudFile;
import java.io.*;
import java.nio.file.*;
import java.sql.SQLException;
import java.util.List;

public class CloudStorageManager {
    private final FileMetadataDAO metadataDAO;
    private final String storageBasePath;
    
    public CloudStorageManager(String storageBasePath) {
        this.metadataDAO = new FileMetadataDAO();
        this.storageBasePath = storageBasePath;
        
        File storageDir = new File(storageBasePath);
        if (!storageDir.exists()) {
            storageDir.mkdirs();
            System.out.println("📁 Created storage folder");
        }
    }
    
    public void uploadFile(String localFilePath, String owner) throws IOException, SQLException {
        File sourceFile = new File(localFilePath);
        if (!sourceFile.exists()) {
            System.out.println("❌ File not found!");
            return;
        }
        
        String fileName = sourceFile.getName();
        String timestamp = String.valueOf(System.currentTimeMillis());
        String cloudFileName = owner + "_" + timestamp + "_" + fileName;
        String cloudFilePath = storageBasePath + File.separator + cloudFileName;
        
        Path source = Paths.get(localFilePath);
        Path destination = Paths.get(cloudFilePath);
        Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
        
        CloudFile cloudFile = new CloudFile(
            fileName, localFilePath, sourceFile.length(),
            getFileExtension(fileName), owner, cloudFilePath
        );
        
        metadataDAO.addFile(cloudFile);
        System.out.println("✅ Upload complete! File ID: " + cloudFile.getFileId());
    }
    
    public void downloadFile(int fileId, String downloadPath) throws SQLException, IOException {
        CloudFile file = metadataDAO.getFileById(fileId);
        if (file == null) {
            System.out.println("❌ File not found!");
            return;
        }
        
        Path cloudFile = Paths.get(file.getStorageLocation());
        if (!Files.exists(cloudFile)) {
            System.out.println("❌ Cloud file missing!");
            return;
        }
        
        File downloadDir = new File(downloadPath);
        if (!downloadDir.exists()) {
            downloadDir.mkdirs();
        }
        
        Path destination = Paths.get(downloadPath, file.getFileName());
        Files.copy(cloudFile, destination, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("✅ Downloaded to: " + destination);
    }
    
    public void deleteFile(int fileId, boolean deleteFromStorage) throws SQLException, IOException {
        CloudFile file = metadataDAO.getFileById(fileId);
        if (file == null) {
            System.out.println("❌ File not found!");
            return;
        }
        
        metadataDAO.deleteFile(fileId);
        System.out.println("✅ Deleted from database");
        
        if (deleteFromStorage) {
            Path storageFile = Paths.get(file.getStorageLocation());
            if (Files.exists(storageFile)) {
                Files.delete(storageFile);
                System.out.println("✅ Deleted from storage");
            }
        }
    }
    
    public void searchFiles(String keyword) throws SQLException {
        List<CloudFile> files = metadataDAO.searchFilesByName(keyword);
        if (files.isEmpty()) {
            System.out.println("📭 No files found");
        } else {
            System.out.println("\n📋 Found " + files.size() + " file(s):");
            displayFiles(files);
        }
    }
    
    public void listAllFiles() throws SQLException {
        List<CloudFile> files = metadataDAO.getAllFiles();
        if (files.isEmpty()) {
            System.out.println("📭 No files in cloud storage");
        } else {
            System.out.println("\n📋 ALL FILES:");
            displayFiles(files);
        }
    }
    
    private void displayFiles(List<CloudFile> files) {
        System.out.println("┌──────┬────────────────────────────────┬─────────────┐");
        System.out.println("│ ID   │ File Name                      │ Size (KB)   │");
        System.out.println("├──────┼────────────────────────────────┼─────────────┤");
        
        for (CloudFile file : files) {
            System.out.printf("│ %-4d │ %-30s │ %-11.2f │\n",
                file.getFileId(),
                shorten(file.getFileName(), 30),
                file.getFileSizeBytes() / 1024.0
            );
        }
        System.out.println("└──────┴────────────────────────────────┴─────────────┘");
    }
    
    private String getFileExtension(String fileName) {
        int lastDot = fileName.lastIndexOf('.');
        if (lastDot > 0) {
            return fileName.substring(lastDot + 1);
        }
        return "unknown";
    }
    
    private String shorten(String text, int maxLength) {
        if (text.length() <= maxLength) return text;
        return text.substring(0, maxLength - 3) + "...";
    }
}