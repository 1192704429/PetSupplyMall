package com.goods.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.goods.api.dao.CommentDao;
import com.goods.api.dto.CommentDTO;
import com.goods.api.service.CommentService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 订单评价业务层实现类
* @author: beautyAuthor
* @create: 2024.11.13 11:28:25
*/
@Service("commentService")
public class CommentServiceImpl extends ServiceImpl<CommentDao, CommentDTO> implements CommentService {

    @Override
    public Page<CommentDTO> basePage(CommentDTO CommentDTO) {
        if (null != CommentDTO.getCurrent() && null != CommentDTO.getPageSize())
            CommentDTO.setCurrent((CommentDTO.getCurrent() - 1) * CommentDTO.getPageSize());
        List<CommentDTO> list = this.baseMapper.findList(CommentDTO);
        int count = this.baseMapper.findPageCount(CommentDTO);
        Page<CommentDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<CommentDTO> findList(CommentDTO CommentDTO) {
        return this.baseMapper.findList(CommentDTO);
    }

}
