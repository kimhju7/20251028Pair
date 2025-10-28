package com.du.pair1028.repository;

import com.du.pair1028.entity.Book;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BookRepositoryImpl implements BookRepositoryCustom {

    @PersistenceContext
    private EntityManager em;

    // 1. 제목으로 찾기
    @Override
    public List<Book> findByTitle(String title) {
        String jpql = "SELECT b FROM Book b WHERE b.title = :title";
        return em.createQuery(jpql, Book.class)
                .setParameter("title", title)
                .getResultList();
    }

    // 2. 제목에 특정 단어가 포함된 게시글 찾기 (LIKE %keyword%)
    @Override
    public List<Book> findByTitleContaining(String keyword) {
        String jpql = "SELECT b FROM Book b WHERE b.title LIKE :keyword";
        return em.createQuery(jpql, Book.class)
                .setParameter("keyword", "%" + keyword + "%")
                .getResultList();
    }

    // 3. 제목과 내용으로 찾기 (AND 조건)
    @Override
    public List<Book> findByTitleAndContent(String title, String bookname) {
        String jpql = "SELECT b FROM Book b WHERE b.title = :title AND b.bookname = :bookname";
        return em.createQuery(jpql, Book.class)
                .setParameter("title", title)
                .setParameter("bookname", bookname)
                .getResultList();
    }

    // 4. 제목에 특정 단어가 포함되고 ID 내림차순 정렬
    @Override
    public List<Book> findByTitleContainingOrderByIdDesc(String keyword) {
        String jpql = "SELECT b FROM Book b WHERE b.title LIKE :keyword ORDER BY b.id DESC";
        return em.createQuery(jpql, Book.class)
                .setParameter("keyword", "%" + keyword + "%")
                .getResultList();
    }
}
