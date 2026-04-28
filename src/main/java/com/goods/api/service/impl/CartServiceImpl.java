package com.goods.api.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.goods.api.dao.CartDao;
import com.goods.api.dto.CartDTO;
import com.goods.api.service.CartService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @description: 购物车表业务层实现类
 * @author: smart_front
 * @create: 2023.03.15 10:22:28
 */
@Service("cartService")
public class CartServiceImpl extends ServiceImpl<CartDao, CartDTO> implements CartService {

    @Override
    public Page<CartDTO> basePage(CartDTO cartDTO) {
        if (null != cartDTO.getCurrent() && null != cartDTO.getPageSize())
            cartDTO.setCurrent((cartDTO.getCurrent() - 1) * cartDTO.getPageSize());
        List<CartDTO> list = this.baseMapper.findList(cartDTO);
        int count = this.baseMapper.findPageCount(cartDTO);
        Page<CartDTO> page = new Page<>();
        page.setTotal(count);
        page.setRecords(list);
        return page;
    }

    @Override
    public List<CartDTO> getCartByUserId(Long userId) {
        CartDTO cartDTO = new CartDTO();
        cartDTO.setUserId(userId);
        return this.baseMapper.findList(cartDTO);
    }

}
