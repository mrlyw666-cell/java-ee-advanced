package com.lyw.blog.service;

import com.lyw.blog.pojo.dataobject.BlogInfo;
import com.lyw.blog.pojo.request.AddBlogRequest;
import com.lyw.blog.pojo.request.UpdateBlogRequest;
import com.lyw.blog.pojo.response.BlogInfoResponse;

import java.util.List;

public interface BlogService {
    List<BlogInfoResponse> getList();

    BlogInfoResponse getBlogDetail(Integer blogId);

    BlogInfo getBlogInfo(Integer blogId);

    Boolean addBlog(AddBlogRequest addBlogRequest);

    Boolean updateBlog(UpdateBlogRequest updateBlogRequest);

    Boolean deleteBlog(Integer blogId);
}
