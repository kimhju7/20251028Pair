package com.du.pair1028.repository;


import com.du.pair1028.entity.Book;

import java.util.List;

public interface BookRepositoryCustom {
    List<Book> findByTitle(String title);
    List<Book> findByTitleContaining(String keyword);
    List<Book> findByTitleAndContent(String title, String bookname);
    List<Book> findByTitleContainingOrderByIdDesc(String keyword);
}
