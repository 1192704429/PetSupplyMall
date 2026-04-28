package com.goods.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.goods.api.dao.GoodsImgsDao;
import com.goods.api.dto.GoodsImgsDTO;
import com.goods.api.service.GoodsImgsService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 宠物图片管理业务层实现类
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
@Service("goodsImgsService")
public class GoodsImgsServiceImpl extends ServiceImpl<GoodsImgsDao, GoodsImgsDTO> implements GoodsImgsService {

    @Override
    public Page<GoodsImgsDTO> basePage(GoodsImgsDTO goodsImgsDTO) {
        if (null != goodsImgsDTO.getCurrent() && null != goodsImgsDTO.getPageSize())
            goodsImgsDTO.setCurrent((goodsImgsDTO.getCurrent() - 1) * goodsImgsDTO.getPageSize());
        List<GoodsImgsDTO> list = this.baseMapper.findList(goodsImgsDTO);
        int count = this.baseMapper.findPageCount(goodsImgsDTO);
        Page<GoodsImgsDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

}
