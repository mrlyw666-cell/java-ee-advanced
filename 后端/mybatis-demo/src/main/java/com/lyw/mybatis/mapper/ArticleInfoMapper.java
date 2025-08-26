package com.lyw.mybatis.mapper;

import com.lyw.mybatis.model.ArticleInfo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ArticleInfoMapper {

    ArticleInfo selectArticleInfoById(Integer id);


}
