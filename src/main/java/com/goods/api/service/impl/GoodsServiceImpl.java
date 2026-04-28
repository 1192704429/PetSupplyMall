package com.goods.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.goods.api.dao.GoodsDao;
import com.goods.api.dto.GoodsDTO;
import com.goods.api.service.GoodsService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 宠物信息管理业务层实现类
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
@Service("goodsService")
public class GoodsServiceImpl extends ServiceImpl<GoodsDao, GoodsDTO> implements GoodsService {

    @Override
    public Page<GoodsDTO> basePage(GoodsDTO goodsDTO) {
        if (null != goodsDTO.getCurrent() && null != goodsDTO.getPageSize())
            goodsDTO.setCurrent((goodsDTO.getCurrent() - 1) * goodsDTO.getPageSize());
        List<GoodsDTO> list = this.baseMapper.findList(goodsDTO);
        int count = this.baseMapper.findPageCount(goodsDTO);
        Page<GoodsDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

}
