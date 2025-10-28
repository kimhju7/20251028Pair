package com.du.pair1028.mapper;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ImageMapper {

    @Delete("DELETE FROM image WHERE book_id = #{bookId}")
    void deleteByBookId(Long bookId);
}

