package com.goods.api.controller;

import com.goods.api.common.BaseController;
import com.goods.api.common.BaseSelectEntity;
import com.goods.api.common.ReturnMsg;
import com.goods.api.dto.*;
import com.goods.api.entity.OrderDetail;
import com.goods.api.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
* @description: 订单评价对外接口层
* @author: comment
* @create: 2024.12.04 11:28:25
*/
@RestController
@RequestMapping("/comment")
public class CommentController extends BaseController<CommentService, CommentDTO> {

    @Autowired
    private OrdersService ordersService;

    @Autowired
    private GoodsService goodsService;

    @Autowired
    private UsersService userService;

    @Autowired
    private OrderDetailService orderDetailService;

    @Override
    @Resource(name = "commentService")
    protected void setBaseService(CommentService commentService) {
        this.baseService = commentService;
    }

    /**
    * 默认分页查询
    * @param CommentDTO
    * @return
    */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody CommentDTO CommentDTO) {
        return ReturnMsg.ok(baseService.basePage(CommentDTO));
    }

    /**
    * 根据XML中的sql语句进行查询
    * @param CommentDTO
    * @return
    */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody CommentDTO CommentDTO) {
        return ReturnMsg.ok(baseService.findList(CommentDTO));
    }

    @Override
    protected void beforeSave(CommentDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

    @PostMapping(value = "/saveComment")
    public ReturnMsg saveComment(@RequestBody CommentDTO commentDTO) {
        Long orderId = commentDTO.getOrderId();
        OrderDetailDTO orderDetailDTO = new OrderDetailDTO();
        orderDetailDTO.setOrderId(orderId);
        List<OrderDetailDTO> list = orderDetailService.findList(orderDetailDTO);
        List<CommentDTO> collect = list.stream().map(item -> {
            CommentDTO dto = new CommentDTO();
            dto.setCreateTime(new Date());
            dto.setOrderId(orderId);
            dto.setGoodsId(item.getGoodId());
            dto.setUserId(commentDTO.getUserId());
            dto.setContent(commentDTO.getContent());
            return dto;
        }).collect(Collectors.toList());
        this.baseService.saveBatch(collect);
        return ReturnMsg.ok();
    }


    @GetMapping("/all/orders")
    public ReturnMsg allOrders() {
        List<BaseSelectEntity> list = new ArrayList<>();
        List<OrdersDTO> dtos = ordersService.list();
            for (OrdersDTO dto : dtos) {
            BaseSelectEntity baseSelectEntity = new BaseSelectEntity();
            baseSelectEntity.setKey(dto.getId());
            baseSelectEntity.setValue(dto.getOrderNo());
            list.add(baseSelectEntity);
        }
        return ReturnMsg.ok(list);
    }

    @GetMapping("/all/goods")
    public ReturnMsg allBeautyProjects() {
        List<BaseSelectEntity> list = new ArrayList<>();
        List<GoodsDTO> dtos = goodsService.list();
            for (GoodsDTO dto : dtos) {
            BaseSelectEntity baseSelectEntity = new BaseSelectEntity();
            baseSelectEntity.setKey(dto.getId());
            baseSelectEntity.setValue(dto.getName());
            list.add(baseSelectEntity);
        }
        return ReturnMsg.ok(list);
    }

    @GetMapping("/all/user")
    public ReturnMsg allUser() {
        List<BaseSelectEntity> list = new ArrayList<>();
        List<UsersDTO> dtos = userService.list();
            for (UsersDTO dto : dtos) {
            BaseSelectEntity baseSelectEntity = new BaseSelectEntity();
            baseSelectEntity.setKey(dto.getId());
            baseSelectEntity.setValue(dto.getNickName());
            list.add(baseSelectEntity);
        }
        return ReturnMsg.ok(list);
    }

}

