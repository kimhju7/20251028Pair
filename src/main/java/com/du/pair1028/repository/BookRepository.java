package com.du.pair1028.repository;


import com.du.pair1028.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> , BookRepositoryCustom{
}
