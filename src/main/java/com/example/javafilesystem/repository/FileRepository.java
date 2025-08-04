package com.example.javafilesystem.repository;

import com.example.javafilesystem.entity.FileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FileRepository extends JpaRepository<FileEntity, Long> {
    
    List<FileEntity> findByFileNameContainingIgnoreCase(String fileName);
    
    List<FileEntity> findByIsDirectory(boolean isDirectory);
    
    @Query("SELECT f FROM FileEntity f WHERE f.filePath LIKE %:path%")
    List<FileEntity> findByFilePathContaining(@Param("path") String path);
    
    List<FileEntity> findByFileSizeGreaterThan(Long size);
    
    @Query("SELECT f FROM FileEntity f WHERE f.fileSize BETWEEN :minSize AND :maxSize")
    List<FileEntity> findByFileSizeBetween(@Param("minSize") Long minSize, @Param("maxSize") Long maxSize);
} 