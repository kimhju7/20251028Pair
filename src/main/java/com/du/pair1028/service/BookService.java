package com.du.pair1028.service;


import com.du.pair1028.entity.Book;
import com.du.pair1028.mapper.BookMapper;
import com.du.pair1028.mapper.ImageMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookMapper bookMapper;
    private final ImageMapper imageMapper;

    public List<Book> findAll() {
        return bookMapper.findAll();
    }

    public Book findById(long id) {
        return bookMapper.findById(id);
    }

    public void create(Book book) {
        bookMapper.insert(book);
    }

    public void update(Book book) {
        bookMapper.update(book);
    }

    @Transactional
    public void delete(long id) {
        imageMapper.deleteByBookId(id);
        bookMapper.delete(id);
    }

    public List<Book> findPage(int offset, int limit) {
        return bookMapper.findPage(offset, limit);
    }

    public int count() {
        return bookMapper.count();
    }



}
