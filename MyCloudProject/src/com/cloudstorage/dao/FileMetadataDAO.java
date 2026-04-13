package com.cloudstorage.dao;
import com.cloudstorage.db.DatabaseConnection;
import com.cloudstorage.models.CloudFile;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class FileMetadataDAO { 
    public void addFile(CloudFile file) throws SQLException {
        String sql = "INSERT INTO file_metadata (file_name, file_path, file_size_bytes, file_type, owner, storage_location) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, file.getFileName());
            pstmt.setString(2, file.getFilePath());
            pstmt.setLong(3, file.getFileSizeBytes());
            pstmt.setString(4, file.getFileType());
            pstmt.setString(5, file.getOwner());
            pstmt.setString(6, file.getStorageLocation());
            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                file.setFileId(rs.getInt(1));
                System.out.println("✅ File saved! ID: " + file.getFileId());
            }
        }
    }
    public CloudFile getFileById(int fileId) throws SQLException {
        String sql = "SELECT * FROM file_metadata WHERE file_id = ? AND is_deleted = FALSE";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, fileId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                CloudFile file = new CloudFile();
                file.setFileId(rs.getInt("file_id"));
                file.setFileName(rs.getString("file_name"));
                file.setFilePath(rs.getString("file_path"));
                file.setFileSizeBytes(rs.getLong("file_size_bytes"));
                file.setFileType(rs.getString("file_type"));
                file.setUploadDate(rs.getTimestamp("upload_date"));
                file.setLastModified(rs.getTimestamp("last_modified"));
                file.setOwner(rs.getString("owner"));
                file.setDeleted(rs.getBoolean("is_deleted"));
                file.setStorageLocation(rs.getString("storage_location"));
                return file;
            }
        }
        return null;
    }
    
    public List<CloudFile> getAllFiles() throws SQLException {
        List<CloudFile> files = new ArrayList<>();
        String sql = "SELECT * FROM file_metadata WHERE is_deleted = FALSE ORDER BY upload_date DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                CloudFile file = new CloudFile();
                file.setFileId(rs.getInt("file_id"));
                file.setFileName(rs.getString("file_name"));
                file.setFilePath(rs.getString("file_path"));
                file.setFileSizeBytes(rs.getLong("file_size_bytes"));
                file.setFileType(rs.getString("file_type"));
                file.setUploadDate(rs.getTimestamp("upload_date"));
                file.setLastModified(rs.getTimestamp("last_modified"));
                file.setOwner(rs.getString("owner"));
                file.setDeleted(rs.getBoolean("is_deleted"));
                file.setStorageLocation(rs.getString("storage_location"));
                files.add(file);
            }
        }
        return files;
    }
    
    public List<CloudFile> searchFilesByName(String searchTerm) throws SQLException {
        List<CloudFile> files = new ArrayList<>();
        String sql = "SELECT * FROM file_metadata WHERE file_name LIKE ? AND is_deleted = FALSE";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, "%" + searchTerm + "%");
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                CloudFile file = new CloudFile();
                file.setFileId(rs.getInt("file_id"));
                file.setFileName(rs.getString("file_name"));
                file.setFilePath(rs.getString("file_path"));
                file.setFileSizeBytes(rs.getLong("file_size_bytes"));
                file.setFileType(rs.getString("file_type"));
                file.setUploadDate(rs.getTimestamp("upload_date"));
                file.setLastModified(rs.getTimestamp("last_modified"));
                file.setOwner(rs.getString("owner"));
                file.setDeleted(rs.getBoolean("is_deleted"));
                file.setStorageLocation(rs.getString("storage_location"));
                files.add(file);
            }
        }
        return files;
    }
    public boolean deleteFile(int fileId) throws SQLException {
        String sql = "UPDATE file_metadata SET is_deleted = TRUE WHERE file_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, fileId);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        }
    }
}