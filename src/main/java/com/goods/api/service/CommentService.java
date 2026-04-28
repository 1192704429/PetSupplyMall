package com.goods.api.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.goods.api.dto.CommentDTO;

import java.util.List;

/**
* @description: 订单评价业务层接口
* @author: beautyAuthor
* @create: 2024.11.13 11:28:25
*/
public interface CommentService extends IService<CommentDTO> {

    /**
    * 默认分页方法
    * @param CommentDTO
    * @return
    */
    Page<CommentDTO> basePage(CommentDTO CommentDTO);


    /**
    * 根据XML中的sql语句进行查询
    * @param CommentDTO
    * @return
    */
    List<CommentDTO> findList(CommentDTO CommentDTO);

}
