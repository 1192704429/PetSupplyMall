# 基于SpringBoot+小程序的在线宠物用品销售商城的设计与实现

> 本文围绕SpringBoot与微信小程序技术，构建了一个面向宠物用品销售的电商平台，满足商家管理与用户购买的双端需求。

## 一、项目背景

该项目旨在解决传统宠物用品销售渠道单一、管理效率低下的问题。主要使用场景包括：宠物商店需要在线展示商品、管理订单与客户；用户希望随时随地通过手机浏览商品、完成购买与咨询。通过前后端分离架构，实现商家后台与用户小程序的协同运作，提升运营效率与用户体验。

## 二、功能模块介绍

系统分为两个端：管理后台端（电脑浏览器）与用户小程序端（手机端）。角色与所属端的对应关系如下：

| 角色 | 所属端 |
| --- | --- |
| 商家管理员 | 管理后台端 |
| 顾客（普通用户） | 用户小程序端 |


![功能模块图](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/azhou_promotion/img/module_structure/func_module_e7e05ef2717940f3b65f80711ccaf65d.png)


## 三、技术栈说明

前端：Vue（管理后台端）、uni-app（用户小程序端）

后端：Java（Spring Boot）

数据库与中间件：MySQL

## 四、核心模块介绍

###### 管理后台端

###### 商家管理员

- 首页展示设置：管理商城名称、Logo、联系电话等
- 宠物分类管理：维护宠物用品分类信息
- 宠物商品管理：上架与编辑宠物用品信息、价格、图文介绍
- 宠物详情图管理：为每件宠物用品维护多张展示图片
- 订单管理：查看订单、处理发货与订单状态
- 公告管理：发布活动通知、养宠须知等公告
- 订单评价查看：查看买家对订单的评价内容
- 留言咨询：查看用户消息并回复沟通
- 用户管理：查看注册用户资料
- 系统人员：维护后台管理员账号
- 经营报表：通过图表查看营业额、分类销售等情况

##### 界面展示

登录页：输入信息登录宠物商城管理员后台

![登录页：输入信息登录宠物商城管理员后台](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/70c0967c-6a94-4f60-8ff6-cf100bae752d.jpg)

首页展示设置：配置商城首页展示的店铺基础信息

![首页展示设置：配置商城首页展示的店铺基础信息](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/e714c2e4-e199-48d6-8e0d-df343572ca6e.jpg)

商品分类管理：维护宠物用品的商品分类信息

![商品分类管理：维护宠物用品的商品分类信息](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/f6a1de5d-9ece-4e87-8ef8-cbcc2d9096d7.jpg)

商品管理页：展示商品列表，维护宠物商品信息与上下架

![商品管理页：展示商品列表，维护宠物商品信息与上下架](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/7c7fd25c-71a6-4cea-809c-a676c29f40ab.jpg)

订单管理页：查看订单列表，处理订单发货与删除

![订单管理页：查看订单列表，处理订单发货与删除](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/a3d8fdef-fdb8-4938-8c36-474364b496d6.jpg)

订单评价页：查看买家对订单商品的评价内容

![订单评价页：查看买家对订单商品的评价内容](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/26da2ca1-f792-4221-814f-575c2d44d83a.jpg)

留言咨询页：查看用户咨询消息并回复沟通

![留言咨询页：查看用户咨询消息并回复沟通](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/1d11652b-c6c2-42e6-8277-a6a398d2c19e.jpg)

公告管理页：展示公告列表，可对公告进行增删改操作

![公告管理页：展示公告列表，可对公告进行增删改操作](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/324cf111-1208-4e54-8222-277a29fbd77a.jpg)

用户管理页：查看管理商城注册用户的相关资料

![用户管理页：查看管理商城注册用户的相关资料](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/142abae6-52d0-470e-8ee2-cf6ac0923202.jpg)

财务报表：查看各类销售经营的财务数据图表

![财务报表：查看各类销售经营的财务数据图表](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/8e3886eb-31b4-4907-8f6f-fd7cc846a438.jpg)


###### 用户小程序端

###### 顾客（普通用户）

- 首页：浏览推荐宠物用品与活动信息
- 分类：按分类筛选查看宠物用品
- 公告：查看店铺公告列表与详情
- 购物车：加入商品、调整数量、去结算
- 订单：查看自己的订单及状态
- 宠物详情：查看单个商品的详细介绍与多图
- 登录注册：注册账号、登录系统
- 个人信息：修改昵称、头像、收货地址等
- 我的收藏：收藏感兴趣的商品
- 在线客服：与商家留言沟通咨询
- 结算支付：提交订单
- 关于我们：查看店铺介绍等信息

##### 界面展示

注册页：填写账号密码，完成小程序新用户注册

![注册页：填写账号密码，完成小程序新用户注册](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/26c919a0-f670-486f-85bd-1028fedf92e0.jpg)

登录页：输入账号密码，登录宠物销售商城小程序

![登录页：输入账号密码，登录宠物销售商城小程序](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/d03e1212-ecc3-4ef5-8ee4-7a8a405efb50.jpg)

首页：浏览店铺活动和店长推荐的宠物用品

![首页：浏览店铺活动和店长推荐的宠物用品](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/0a14f593-3a8e-4afd-8c47-66158e8a68fb.jpg)

分类页：按分类展示宠物用品，供用户浏览选购

![分类页：按分类展示宠物用品，供用户浏览选购](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/bf71f614-ff62-4691-8cbf-8e13cfc8d742.jpg)

详情页：展示金鱼饲料商品详情，可订购或加入购物车

![详情页：展示金鱼饲料商品详情，可订购或加入购物车](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/4495f666-f015-4c12-8962-89c2155f42cc.jpg)

购物车：展示已加购的宠物商品，可调整数量后结算

![购物车：展示已加购的宠物商品，可调整数量后结算](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/9d1cda9e-fa4e-47c7-8eb3-16f8c21d92cd.jpg)

结算页：确认订单商品信息，准备提交订单

![结算页：确认订单商品信息，准备提交订单](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/b55894b5-cce8-495b-899f-034c212ff2c2.jpg)

订单页：查看自己待发货状态的订单列表

![订单页：查看自己待发货状态的订单列表](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/6e93b17b-4f81-4495-8331-6aa1cfba4ae6.jpg)

个人中心页：展示个人中心各类功能入口供用户操作

![个人中心页：展示个人中心各类功能入口供用户操作](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/99c39702-55d9-4faf-8d28-3ca43dfaa962.jpg)

公告列表页：展示店铺公告列表，供用户查看各类公告

![公告列表页：展示店铺公告列表，供用户查看各类公告](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/a0eec65f-1a45-4f64-8b3e-b0765f49b912.jpg)

在线客服页：用户和商家在线客服咨询商品相关问题

![在线客服页：用户和商家在线客服咨询商品相关问题](https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2026-04-27/450133f9-8d60-443f-845a-3422590e55fb.jpg)


## 五、主要业务流程

1. 用户在微信小程序中浏览首页或分类页面，查看宠物用品信息
2. 用户点击商品进入详情页，查看图文介绍与多张展示图片
3. 用户将商品加入购物车，或在商品详情页直接点击购买
4. 用户进入购物车调整商品数量，点击去结算
5. 用户填写或确认收货地址，提交订单并完成支付
6. 系统生成订单，商家管理员在后台查看并处理订单发货
7. 用户收到商品后，可在订单中提交评价
8. 商家管理员在后台查看评价，并通过留言咨询功能与用户沟通

## 六、项目拓展性

- 增加宠物社区功能，允许用户分享养宠经验与晒单
- 接入第三方物流接口，实现订单物流动态追踪
- 增加优惠券与积分系统，提升用户复购率
- 支持多商家入驻，发展为宠物用品平台模式
- 引入AI推荐算法，基于用户浏览与购买行为推荐个性化商品

## 代码说明 
本仓库为项目的 **后端核心代码部分** 主要用于展示系统的业务设计思路与后端实现方式 出于学习展示与版权保护考虑 前端实现、完整数据库脚本及部署配置未在本仓库中公开 

##  项目交流 
本项目用于学习展示 如需项目完整功能演示、答辩说明或技术交流 请前往作者 GitHub 主页查看联系方式