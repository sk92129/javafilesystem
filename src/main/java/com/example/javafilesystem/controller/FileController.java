package com.example.javafilesystem.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/files")
@CrossOrigin(origins = "*")
public class FileController {

    @GetMapping("/list")
    public ResponseEntity<List<String>> listFiles(@RequestParam(defaultValue = ".") String path) {
        try {
            Path directory = Paths.get(path);
            if (!Files.exists(directory) || !Files.isDirectory(directory)) {
                return ResponseEntity.badRequest().build();
            }
            
            List<String> files = Files.list(directory)
                    .map(Path::toString)
                    .collect(Collectors.toList());
            
            return ResponseEntity.ok(files);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/info")
    public ResponseEntity<FileInfo> getFileInfo(@RequestParam String path) {
        try {
            File file = new File(path);
            if (!file.exists()) {
                return ResponseEntity.notFound().build();
            }
            
            FileInfo fileInfo = new FileInfo();
            fileInfo.setName(file.getName());
            fileInfo.setPath(file.getAbsolutePath());
            fileInfo.setSize(file.length());
            fileInfo.setDirectory(file.isDirectory());
            fileInfo.setReadable(file.canRead());
            fileInfo.setWritable(file.canWrite());
            
            return ResponseEntity.ok(fileInfo);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping("/create-directory")
    public ResponseEntity<String> createDirectory(@RequestParam String path) {
        try {
            File directory = new File(path);
            if (directory.exists()) {
                return ResponseEntity.badRequest().body("Directory already exists");
            }
            
            boolean created = directory.mkdirs();
            if (created) {
                return ResponseEntity.ok("Directory created successfully");
            } else {
                return ResponseEntity.internalServerError().body("Failed to create directory");
            }
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error creating directory: " + e.getMessage());
        }
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file, 
                                           @RequestParam(defaultValue = ".") String destination) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body("Please select a file to upload");
            }

            // Create destination directory if it doesn't exist
            Path destinationPath = Paths.get(destination);
            if (!Files.exists(destinationPath)) {
                Files.createDirectories(destinationPath);
            }

            // Create the full file path
            Path filePath = destinationPath.resolve(file.getOriginalFilename());
            
            // Check if file already exists
            if (Files.exists(filePath)) {
                return ResponseEntity.badRequest().body("File already exists: " + file.getOriginalFilename());
            }

            // Save the file
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            
            return ResponseEntity.ok("File uploaded successfully: " + file.getOriginalFilename() + 
                                   " to " + filePath.toAbsolutePath());
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body("Error uploading file: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error uploading file: " + e.getMessage());
        }
    }

    public static class FileInfo {
        private String name;
        private String path;
        private long size;
        private boolean directory;
        private boolean readable;
        private boolean writable;

        // Getters and Setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        
        public String getPath() { return path; }
        public void setPath(String path) { this.path = path; }
        
        public long getSize() { return size; }
        public void setSize(long size) { this.size = size; }
        
        public boolean isDirectory() { return directory; }
        public void setDirectory(boolean directory) { this.directory = directory; }
        
        public boolean isReadable() { return readable; }
        public void setReadable(boolean readable) { this.readable = readable; }
        
        public boolean isWritable() { return writable; }
        public void setWritable(boolean writable) { this.writable = writable; }
    }
} 