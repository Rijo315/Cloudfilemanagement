package com.cloudstorage.models;
import java.sql.Timestamp;
public class CloudFile {
    private int fileId;
    private String fileName;
    private String filePath;
    private long fileSizeBytes;
    private String fileType;
    private Timestamp uploadDate;
    private Timestamp lastModified;
    private String owner;
    private boolean isDeleted;
    private String storageLocation;
    public CloudFile(String fileName, String filePath, long fileSizeBytes, 
                     String fileType, String owner, String storageLocation) {
        this.fileName = fileName;
        this.filePath = filePath;
        this.fileSizeBytes = fileSizeBytes;
        this.fileType = fileType;
        this.owner = owner;
        this.storageLocation = storageLocation;
        this.isDeleted = false;
    }
    public CloudFile() {}
    public int getFileId() { return fileId; }
    public String getFileName() { return fileName; }
    public String getFilePath() { return filePath; }
    public long getFileSizeBytes() { return fileSizeBytes; }
    public String getFileType() { return fileType; }
    public Timestamp getUploadDate() { return uploadDate; }
    public Timestamp getLastModified() { return lastModified; }
    public String getOwner() { return owner; }
    public boolean isDeleted() { return isDeleted; }
    public String getStorageLocation() { return storageLocation; }
    public void setFileId(int fileId) { this.fileId = fileId; }
    public void setFileName(String fileName) { this.fileName = fileName; }
    public void setFilePath(String filePath) { this.filePath = filePath; }
    public void setFileSizeBytes(long fileSizeBytes) { this.fileSizeBytes = fileSizeBytes; }
    public void setFileType(String fileType) { this.fileType = fileType; }
    public void setUploadDate(Timestamp uploadDate) { this.uploadDate = uploadDate; }
    public void setLastModified(Timestamp lastModified) { this.lastModified = lastModified; }
    public void setOwner(String owner) { this.owner = owner; }
    public void setDeleted(boolean deleted) { isDeleted = deleted; }
    public void setStorageLocation(String storageLocation) { this.storageLocation = storageLocation; }
}