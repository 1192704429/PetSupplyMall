package com.goods.api.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.goods.api.common.BaseController;
import com.goods.api.common.BaseSelectEntity;
import com.goods.api.common.ReturnMsg;
import com.goods.api.dto.NoticeDTO;
import com.goods.api.service.NoticeService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @description: 公告信息表对外接口层
 * @author: wuming
 * @create: 2024.05.07 14:09:31
 */
@RestController
@RequestMapping("/notice")
public class NoticeController extends BaseController<NoticeService, NoticeDTO> {

    @Override
    @Resource(name = "noticeService")
    protected void setBaseService(NoticeService noticeService) {
        this.baseService = noticeService;
    }

    /**
     * 默认分页查询
     *
     * @param noticeDTO
     * @return
     */
    @PostMapping("/page")
    public ReturnMsg page(@RequestBody NoticeDTO noticeDTO) {
        return ReturnMsg.ok(baseService.basePage(noticeDTO));
    }

    /**
     * 根据XML中的sql语句进行查询
     *
     * @param noticeDTO
     * @return
     */
    @PostMapping(value = "/findList")
    public ReturnMsg findList(@RequestBody NoticeDTO noticeDTO) {
        return ReturnMsg.ok(baseService.findList(noticeDTO));
    }

    @Override
    protected void beforeSave(NoticeDTO entity) throws Exception {
        entity.setCreateTime(new Date());
        super.beforeSave(entity);
    }

    /**
     * 首页推荐
     * @return
     */
    @GetMapping("/new")
    public ReturnMsg getNewNotice() {
        LambdaQueryWrapper<NoticeDTO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(NoticeDTO::getType,1);
        queryWrapper.orderByDesc(NoticeDTO::getCreateTime);
        return ReturnMsg.ok(this.baseService.list(queryWrapper));
    }

}

