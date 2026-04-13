package com.cloudstorage;
import com.cloudstorage.manager.CloudStorageManager;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        System.out.println("🌟 CLOUD STORAGE MANAGER 🌟");
        System.out.println("===========================\n");
        
        CloudStorageManager manager = new CloudStorageManager("./cloud_storage");
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n📌 MAIN MENU");
            System.out.println("1. Upload a file");
            System.out.println("2. Download a file");
            System.out.println("3. Delete a file");
            System.out.println("4. Search files");
            System.out.println("5. List all files");
            System.out.println("6. Exit");
            System.out.print("\nChoose option (1-6): ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            try {
                switch (choice) {
                    case 1:
                        System.out.print("File path (e.g., C:\\Users\\YourName\\Desktop\\test.txt): ");
                        String filePath = scanner.nextLine();
                        System.out.print("Your name: ");
                        String owner = scanner.nextLine();
                        manager.uploadFile(filePath, owner);
                        break;
                        
                    case 2:
                        System.out.print("File ID: ");
                        int fileId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Download folder (e.g., C:\\Users\\YourName\\Desktop): ");
                        String downloadPath = scanner.nextLine();
                        manager.downloadFile(fileId, downloadPath);
                        break;
                        
                    case 3:
                        System.out.print("File ID: ");
                        int deleteId = scanner.nextInt();
                        System.out.print("Delete from storage too? (true/false): ");
                        boolean deleteStorage = scanner.nextBoolean();
                        manager.deleteFile(deleteId, deleteStorage);
                        break;
                        
                    case 4:
                        System.out.print("Search keyword: ");
                        String keyword = scanner.nextLine();
                        manager.searchFiles(keyword);
                        break;
                        
                    case 5:
                        manager.listAllFiles();
                        break;
                        
                    case 6:
                        System.out.println("Goodbye! 👋");
                        scanner.close();
                        System.exit(0);
                        break;
                        
                    default:
                        System.out.println("Invalid choice! Try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}