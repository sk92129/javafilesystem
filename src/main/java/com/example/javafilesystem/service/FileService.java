package com.example.javafilesystem.service;

import com.example.javafilesystem.entity.FileEntity;
import com.example.javafilesystem.repository.FileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class FileService {
    
    @Autowired
    private FileRepository fileRepository;
    
    public List<FileEntity> getAllFiles() {
        return fileRepository.findAll();
    }
    
    public Optional<FileEntity> getFileById(Long id) {
        return fileRepository.findById(id);
    }
    
    public List<FileEntity> searchFilesByName(String fileName) {
        return fileRepository.findByFileNameContainingIgnoreCase(fileName);
    }
    
    public List<FileEntity> getDirectories() {
        return fileRepository.findByIsDirectory(true);
    }
    
    public List<FileEntity> getFiles() {
        return fileRepository.findByIsDirectory(false);
    }
    
    public FileEntity saveFileInfo(String filePath) {
        try {
            File file = new File(filePath);
            if (!file.exists()) {
                throw new RuntimeException("File does not exist: " + filePath);
            }
            
            FileEntity fileEntity = new FileEntity();
            fileEntity.setFileName(file.getName());
            fileEntity.setFilePath(file.getAbsolutePath());
            fileEntity.setFileSize(file.length());
            fileEntity.setDirectory(file.isDirectory());
            fileEntity.setCreatedAt(LocalDateTime.now());
            fileEntity.setLastModified(LocalDateTime.now());
            
            return fileRepository.save(fileEntity);
        } catch (Exception e) {
            throw new RuntimeException("Error saving file info: " + e.getMessage());
        }
    }
    
    public void deleteFileInfo(Long id) {
        fileRepository.deleteById(id);
    }
    
    public List<FileEntity> getFilesBySizeRange(Long minSize, Long maxSize) {
        return fileRepository.findByFileSizeBetween(minSize, maxSize);
    }
    
    public List<FileEntity> getLargeFiles(Long sizeThreshold) {
        return fileRepository.findByFileSizeGreaterThan(sizeThreshold);
    }
    
    public boolean scanDirectory(String directoryPath) {
        try {
            Path path = Paths.get(directoryPath);
            if (!Files.exists(path) || !Files.isDirectory(path)) {
                return false;
            }
            
            Files.walk(path)
                    .filter(Files::isRegularFile)
                    .forEach(filePath -> {
                        FileEntity fileEntity = new FileEntity();
                        fileEntity.setFileName(filePath.getFileName().toString());
                        fileEntity.setFilePath(filePath.toString());
                        fileEntity.setFileSize(filePath.toFile().length());
                        fileEntity.setDirectory(false);
                        fileEntity.setCreatedAt(LocalDateTime.now());
                        fileEntity.setLastModified(LocalDateTime.now());
                        fileRepository.save(fileEntity);
                    });
            
            return true;
        } catch (Exception e) {
            throw new RuntimeException("Error scanning directory: " + e.getMessage());
        }
    }
} 