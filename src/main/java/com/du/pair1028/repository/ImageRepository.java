package com.du.pair1028.repository;

import com.du.pair1028.entity.Image;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ImageRepository extends JpaRepository<Image, Long> {
    List<Image> findByBookId(Long bookId);
}
