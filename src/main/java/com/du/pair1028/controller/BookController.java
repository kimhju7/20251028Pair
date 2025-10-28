package com.du.pair1028.controller;

import com.du.pair1028.entity.Book;
import com.du.pair1028.entity.Image;
import com.du.pair1028.mapper.BookMapper;
import com.du.pair1028.repository.BookRepository;
import com.du.pair1028.repository.ImageRepository;
import com.du.pair1028.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Controller
@RequiredArgsConstructor
public class BookController {

    private final BookRepository bookRepository;
    private final ImageRepository imageRepository;
    private final BookMapper bookMapper;
    private final BookService bookService;

    @Value("C:/book-springboot/uploads")
    private String uploadPath;

    //게시글 목록
    @GetMapping("/books")
    public String list(@RequestParam(required = false) String keyword, Model model) {
        List<Book> books = (keyword != null && !keyword.isEmpty())
                ? bookRepository.findByTitleContaining(keyword)
                : bookRepository.findAll();
        model.addAttribute("books", books);

        return "list";
    }

    // 글 작성 폼
    @GetMapping("/books/new")
    public String createForm(Model model) {
        model.addAttribute("book", new Book());
        return "form";
    }

    // 글 작성 처리
    @PostMapping("/books")
    public String create(@ModelAttribute Book book,
                         @RequestParam("files")MultipartFile[] files) throws IOException {

        List<Image> uploadeImages = new ArrayList<>();

        for (MultipartFile file : files) {
            if (!file.isEmpty()) {
                String originalFilename = file.getOriginalFilename();
                String uuid = UUID.randomUUID().toString();
                String newFilename = uuid + "." + originalFilename;

                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) uploadDir.mkdirs();

                File destFile = new File(uploadDir, newFilename);
                file.transferTo(destFile);

                Image image = new Image();
                image.setFileName(originalFilename);
                image.setFilePath("/uploads/" + newFilename);
                image.setBook(book);

                uploadeImages.add(image);


            }
        }
        book.setImages(uploadeImages);
        bookRepository.save(book);

        return "redirect:/books";
    }


    // 게시글 상세 보기
    @GetMapping("/books/{id}")
    public String viewbook(@PathVariable Long id, Model model) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid book ID"));

        model.addAttribute("book", book);
        return "detail";
    }

    // 글 수정 폼
    @GetMapping("/books/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Optional<Book> book = bookRepository.findById(id);
        model.addAttribute("book", book);
        return "form";
    }

    // 글 수정 처리
    @PostMapping("/books/{id}/edit")
    public String update(@PathVariable Long id,
                         @RequestParam String title,
                         @RequestParam String bookname,
                         @RequestParam String content,
                         @RequestParam String writer,
                         @RequestParam double review) {
        Book book = new Book();
        book.setId(id);
        book.setTitle(title);
        book.setBookname(bookname);
        book.setContent(content);
        book.setWriter(writer);
        book.setReview(review);
        bookService.update(book);
        return "redirect:/books/" + id;
    }


    // 글 삭제 처리
    @PostMapping("/books/{id}/delete")
    public String delete(@PathVariable Long id) {
        bookService.delete(id);
        return "redirect:/books";
    }
}
