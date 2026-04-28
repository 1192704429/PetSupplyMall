package com.goods.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.goods.api.dao.TypeDao;
import com.goods.api.dto.TypeDTO;
import com.goods.api.service.TypeService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @description: 宠物分类业务层实现类
* @author: smart_front
* @create: 2023.03.15 10:22:28
*/
@Service("typeService")
public class TypeServiceImpl extends ServiceImpl<TypeDao, TypeDTO> implements TypeService {

    @Override
    public Page<TypeDTO> basePage(TypeDTO typeDTO) {
        if (null != typeDTO.getCurrent() && null != typeDTO.getPageSize())
            typeDTO.setCurrent((typeDTO.getCurrent() - 1) * typeDTO.getPageSize());
        List<TypeDTO> list = this.baseMapper.findList(typeDTO);
        int count = this.baseMapper.findPageCount(typeDTO);
        Page<TypeDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

}
