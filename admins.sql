/*
 Navicat Premium Data Transfer

 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 50726
 Source Host           : localhost:3306
 Source Schema         : 20241202pet

 Target Server Type    : MySQL
 Target Server Version : 50726
 File Encoding         : 65001

 Date: 06/12/2024 14:57:30
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for admins
-- ----------------------------
DROP TABLE IF EXISTS `admins`;
CREATE TABLE `admins`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户名(select)',
  `pass_word` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '密码',
  `head_img` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '头像(img)',
  `nick_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `create_time` datetime(0) NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '管理员' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of admins
-- ----------------------------
INSERT INTO `admins` VALUES (1, 'admin', 'admin', 'http://localhost:8092/pet/5ca52f90-12a2-4992-9e5d-1d6040425078.jpg', 'azhou', '2023-03-15 10:05:51');

-- ----------------------------
-- Table structure for cart
-- ----------------------------
DROP TABLE IF EXISTS `cart`;
CREATE TABLE `cart`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户ID',
  `good_id` bigint(20) NULL DEFAULT NULL COMMENT '宠物ID',
  `num` int(20) NULL DEFAULT NULL COMMENT '数量',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '购物车表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cart
-- ----------------------------
INSERT INTO `cart` VALUES (4, 10, 2439, 1, '2024-12-05 13:57:42');
INSERT INTO `cart` VALUES (5, 10, 2463, 1, '2024-12-05 14:05:17');

-- ----------------------------
-- Table structure for comment
-- ----------------------------
DROP TABLE IF EXISTS `comment`;
CREATE TABLE `comment`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '评价编号',
  `order_id` bigint(20) NULL DEFAULT NULL COMMENT '订单编号',
  `goods_id` bigint(20) NULL DEFAULT NULL COMMENT '商品编号',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户编号',
  `content` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '评价内容',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '评价时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '订单评价' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of comment
-- ----------------------------
INSERT INTO `comment` VALUES (7, 53, 2449, 10, '哈哈 非常不错', '2024-12-04 16:26:01');
INSERT INTO `comment` VALUES (8, 55, 2449, 10, '666，非常不错', '2024-12-04 16:35:14');
INSERT INTO `comment` VALUES (9, 55, 2436, 10, '666，非常不错', '2024-12-04 16:35:14');
INSERT INTO `comment` VALUES (10, 55, 2449, 10, '非常不错', '2024-12-04 18:01:15');
INSERT INTO `comment` VALUES (11, 55, 2436, 10, '非常不错', '2024-12-04 18:01:15');

-- ----------------------------
-- Table structure for good_imgs
-- ----------------------------
DROP TABLE IF EXISTS `good_imgs`;
CREATE TABLE `good_imgs`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `img_url` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图片链接',
  `good_id` bigint(20) NULL DEFAULT NULL COMMENT '宠物ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '宠物详情图片表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of good_imgs
-- ----------------------------
INSERT INTO `good_imgs` VALUES (1, 'http://localhost:8092/pet/c6c4d2f8-99c4-4463-a4cd-7032fbb1621b.jpg', 2461);
INSERT INTO `good_imgs` VALUES (2, 'http://localhost:8092/pet/29c4ff9a-cd55-4027-b858-f93787a40f21.jpg', 2461);
INSERT INTO `good_imgs` VALUES (3, 'http://localhost:8092/pet/2318d6f6-03c2-49fd-8b17-133060fb1308.jpg', 2461);

-- ----------------------------
-- Table structure for goods
-- ----------------------------
DROP TABLE IF EXISTS `goods`;
CREATE TABLE `goods`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '宠物编号',
  `name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '宠物名称',
  `info` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '简介',
  `unit` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '单位',
  `price` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '单价',
  `detail` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '详细信息',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `img_url` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '展示大图',
  `type_id` bigint(20) NULL DEFAULT NULL COMMENT '分类ID',
  `is_index` int(20) NULL DEFAULT NULL COMMENT '首页推荐[0:是,1:否]',
  `banner` int(20) NULL DEFAULT NULL COMMENT '轮播[0:是,1:否]',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2466 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '宠物信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of goods
-- ----------------------------
INSERT INTO `goods` VALUES (2421, '边牧宝', '一只边牧犬，毛色黑白相间带斑点。', '只', '100', '这只边牧犬非常活泼，喜欢户外运动。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/144e5c83-5142-4d6c-950b-c604dcf492be.jpeg', 14, 1, 1);
INSERT INTO `goods` VALUES (2422, '边牧星', '一只边牧犬，毛色黑白相间带斑点，非常可爱。', '只', '100', '这只边牧犬非常温顺，喜欢安静的环境。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/b314b50b-c232-429d-bdf8-24d2a4efc6cb.jpeg', 14, 1, 1);
INSERT INTO `goods` VALUES (2423, '边牧风', '一只边牧犬，毛色黑白相间带斑点，非常聪明。', '只', '100', '这只边牧犬非常聪明，喜欢探索新事物。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/b9483e0e-fd98-4e74-abd3-62b7e049f459.jpeg', 14, 1, 1);
INSERT INTO `goods` VALUES (2424, '边牧影', '一只边牧犬，毛色黑白相间带斑点，非常神秘。', '只', '100', '这只边牧犬非常独立，喜欢独处。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/e535d6df-03e6-488c-a0be-41d89e30f587.jpeg', 14, 1, 1);
INSERT INTO `goods` VALUES (2426, '阿拉斯加宝', '一只阿拉斯加犬，毛色白色长卷。', '只', '100', '这只阿拉斯加犬非常活泼，喜欢户外运动。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/6fe6e936-647b-4149-94b4-458273bf9c41.jpeg', 13, 1, 1);
INSERT INTO `goods` VALUES (2427, '阿拉斯加星', '一只阿拉斯加犬，毛色白色长卷，非常可爱。', '只', '100', '这只阿拉斯加犬非常温顺，喜欢安静的环境。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/512df13d-11b0-46fd-81dd-d69bedd7da49.jpeg', 13, 1, 1);
INSERT INTO `goods` VALUES (2428, '阿拉斯加风', '一只阿拉斯加犬，毛色白色长卷，非常聪明。', '只', '100', '这只阿拉斯加犬非常聪明，喜欢探索新事物。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/cccea388-c3c5-4b9c-a9be-e7d20b7b4fc0.jpeg', 13, 1, 1);
INSERT INTO `goods` VALUES (2429, '阿拉斯加影', '一只阿拉斯加犬，毛色白色长卷，非常神秘。', '只', '100', '这只阿拉斯加犬非常独立，喜欢独处。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/dde727e1-0717-44aa-a428-fcf30b268a91.jpeg', 13, 1, 1);
INSERT INTO `goods` VALUES (2430, '阿拉斯加光', '一只阿拉斯加犬，毛色白色长卷，非常开朗。', '只', '100', '这只阿拉斯加犬非常开朗，喜欢与人互动。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/a484ce9c-c529-4854-9fdc-785b00f9bb5e.jpeg', 13, 1, 1);
INSERT INTO `goods` VALUES (2431, '哈士奇宝', '一只哈士奇犬，毛色黑白相间。', '只', '100', '这只哈士奇犬非常活泼，喜欢户外运动。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/9c2b36e6-904f-4f3f-935f-76b360ee27ba.jpeg', 12, 0, 0);
INSERT INTO `goods` VALUES (2432, '哈士奇星', '一只哈士奇犬，毛色黑白相间，非常可爱。', '只', '100', '这只哈士奇犬非常温顺，喜欢安静的环境。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/11671f4e-afd3-4bb5-b70c-5284d9c66873.jpeg', 12, 1, 1);
INSERT INTO `goods` VALUES (2433, '哈士奇风', '一只哈士奇犬，毛色黑白相间，非常聪明。', '只', '100', '这只哈士奇犬非常聪明，喜欢探索新事物。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/744a7ce4-9796-4af8-b98c-1c71e945daf1.jpg', 12, 1, 1);
INSERT INTO `goods` VALUES (2434, '哈士奇影', '一只哈士奇犬，毛色黑白相间，非常神秘。', '只', '100', '这只哈士奇犬非常独立，喜欢独处。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/acdebc8c-374b-45fe-b18f-6804019778a6.jpeg', 12, 1, 1);
INSERT INTO `goods` VALUES (2435, '哈士奇光', '一只哈士奇犬，毛色黑白相间，非常开朗。', '只', '100', '这只哈士奇犬非常开朗，喜欢与人互动。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/0327f412-f3c1-4d38-951e-65c4e7ad5927.jpeg', 12, 1, 1);
INSERT INTO `goods` VALUES (2436, '金毛宝', '一只金毛犬，毛色金黄闪亮。', '只', '100', '这只金毛犬非常活泼，喜欢户外运动。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/1d8c5cbf-383c-4f55-92f0-0b00b2aed919.jpg', 11, 0, 0);
INSERT INTO `goods` VALUES (2437, '金毛星', '一只金毛犬，毛色金黄闪亮，非常可爱。', '只', '100', '这只金毛犬非常温顺，喜欢安静的环境。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/e5e4b9e3-905a-4fed-87b7-f7f1084ad057.jpeg', 11, 1, 1);
INSERT INTO `goods` VALUES (2438, '金毛风', '一只金毛犬，毛色金黄闪亮，非常聪明。', '只', '100', '这只金毛犬非常聪明，喜欢探索新事物。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/3c3ac52c-4da0-4da0-ab7b-2bec6d628b0c.jpeg', 11, 1, 1);
INSERT INTO `goods` VALUES (2439, '金毛影', '一只金毛犬，毛色金黄闪亮，非常神秘。', '只', '100', '这只金毛犬非常独立，喜欢独处。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/86d5c3e2-064d-4642-8332-adedbd5ef9ca.jpg', 11, 1, 1);
INSERT INTO `goods` VALUES (2440, '金毛光', '一只金毛犬，毛色金黄闪亮，非常开朗。', '只', '100', '这只金毛犬非常开朗，喜欢与人互动。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/fa352ab4-05a4-499d-8d88-1385a26e43f1.jpeg', 11, 1, 1);
INSERT INTO `goods` VALUES (2441, '无毛宝', '一只无毛的猫咪，非常干净整洁。', '只', '100', '这只无毛的猫咪非常独立，喜欢独处。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/bf354795-f471-42e0-8beb-db2023951aec.jpeg', 5, 0, 1);
INSERT INTO `goods` VALUES (2442, '无毛星', '一只无毛的猫咪，非常干净整洁，非常可爱。', '只', '100', '这只无毛的猫咪非常温顺，喜欢安静的环境。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/88adeb27-c6f8-4ab7-9c05-ede610e8b0c0.jpeg', 5, 1, 1);
INSERT INTO `goods` VALUES (2443, '无毛风', '一只无毛的猫咪，非常干净整洁，非常活泼。', '只', '100', '这只无毛的猫咪非常聪明，喜欢探索新事物。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/5b3f3b7d-3159-4015-a9c7-5d8217579a56.jpeg', 5, 1, 1);
INSERT INTO `goods` VALUES (2444, '无毛影', '一只无毛的猫咪，非常干净整洁，非常神秘。', '只', '100', '这只无毛的猫咪非常独立，喜欢独处。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/f954dc8b-22ea-4bc4-92e2-e38c9bf1febb.jpeg', 5, 1, 1);
INSERT INTO `goods` VALUES (2445, '无毛光', '一只无毛的猫咪，非常干净整洁，非常开朗。', '只', '100', '这只无毛的猫咪非常开朗，喜欢与人互动。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/c2dd48cc-1d52-4adf-a9b0-730b05140f3a.jpeg', 5, 1, 1);
INSERT INTO `goods` VALUES (2446, '金毛', '一只金渐层的猫咪，毛色金色闪耀。', '只', '100', '这只金渐层的猫咪非常高贵，喜欢安静的环境。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/2eb33694-c15a-45a4-8c44-8dfae6359a40.jpeg', 4, 1, 1);
INSERT INTO `goods` VALUES (2447, '金影', '一只金渐层的猫咪，毛色金色闪耀，非常神秘。', '只', '100', '这只金渐层的猫咪非常独立，喜欢独处。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/3f59d9b2-2e76-40f4-b632-0306fa0cb111.jpeg', 4, 1, 1);
INSERT INTO `goods` VALUES (2448, '金风', '一只金渐层的猫咪，毛色金色闪耀，非常活泼。', '只', '100', '这只金渐层的猫咪非常聪明，喜欢探索新事物。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/b61368ec-a380-4ab3-8336-997c10757848.jpeg', 4, 1, 1);
INSERT INTO `goods` VALUES (2449, '金星', '一只金渐层的猫咪，毛色金色闪耀，非常可爱。', '只', '100', '这只金渐层的猫咪非常温顺，喜欢安静的环境。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/15ad4c6b-7bda-4e4f-886c-82ca0f3707cb.jpeg', 4, 0, 0);
INSERT INTO `goods` VALUES (2450, '金光', '一只金渐层的猫咪，毛色金色闪耀，非常阳光。', '只', '100', '这只金渐层的猫咪非常开朗，喜欢与人互动。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/ca8baab6-e32e-4489-9d5f-63d28f10b8c8.jpg', 4, 1, 1);
INSERT INTO `goods` VALUES (2451, '银毛', '一只银渐层的猫咪，毛色银白相间。', '只', '100', '这只银渐层的猫咪非常优雅，喜欢安静的环境。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/c5ee87aa-d97a-4c20-9f8a-4969c4cb5757.jpeg', 3, 1, 1);
INSERT INTO `goods` VALUES (2452, '银影', '一只银渐层的猫咪，毛色银白相间，非常神秘。', '只', '100', '这只银渐层的猫咪非常独立，喜欢独处。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/6babff03-2a5a-41a9-845c-db3a0d4422cd.jpeg', 3, 1, 1);
INSERT INTO `goods` VALUES (2453, '银风', '一只银渐层的猫咪，毛色银白相间，非常活泼。', '只', '100', '这只银渐层的猫咪非常聪明，喜欢探索新事物。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/c270968b-b545-4e54-b09d-299ad2e54b03.jpeg', 3, 1, 1);
INSERT INTO `goods` VALUES (2454, '银星', '一只银渐层的猫咪，毛色银白相间，非常可爱。', '只', '100', '这只银渐层的猫咪非常温顺，喜欢安静的环境。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/1def8c95-9928-464e-802a-e99a7ea9117f.jpeg', 3, 1, 1);
INSERT INTO `goods` VALUES (2455, '银光', '一只银渐层的猫咪，毛色银白相间，非常阳光。', '只', '100', '这只银渐层的猫咪非常开朗，喜欢与人互动。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/86498696-70f6-42e4-b9ee-566012dbb3bf.jpeg', 3, 1, 1);
INSERT INTO `goods` VALUES (2456, '蓝宝', '一只蓝色的蓝猫，毛色深蓝，眼睛亮晶晶。', '只', '100', '这只蓝猫非常活泼，喜欢在户外奔跑。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/95609822-ed9a-4b07-978c-99fd8f9df9a7.jpeg', 2, 1, 1);
INSERT INTO `goods` VALUES (2457, '蓝星', '一只蓝色的蓝猫，毛色深沉，非常可爱。', '只', '100', '这只蓝猫非常温顺，喜欢安静的环境。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/68155fa8-3ff2-4847-b532-764cba762737.jpg', 2, 1, 1);
INSERT INTO `goods` VALUES (2458, '蓝风', '一只蓝色的蓝猫，毛色亮丽，非常活泼。', '只', '100', '这只蓝猫非常聪明，喜欢探索新事物。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/c5dff2a8-a491-4309-a9e5-5613b65ef30b.jpeg', 2, 1, 1);
INSERT INTO `goods` VALUES (2459, '蓝影', '一只蓝色的蓝猫，毛色深邃，非常神秘。', '只', '100', '这只蓝猫非常独立，喜欢独处。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/acd94dc9-847e-478d-a6fb-14d04db487a4.jpeg', 2, 0, 1);
INSERT INTO `goods` VALUES (2460, '蓝光', '一只蓝色的蓝猫，毛色亮丽，非常阳光。', '只', '100', '这只蓝猫非常开朗，喜欢与人互动。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/2609f996-0f68-4d3c-bcfd-38917ba9d5cc.jpeg', 2, 1, 1);
INSERT INTO `goods` VALUES (2461, '小毛球', '一只活泼可爱的布偶猫，毛色为白色，眼睛大而明亮。', '只', '100', '这只布偶猫非常可爱，性格温和，喜欢和人互动。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/016beecf-a4ed-4463-93a2-605390dbc4fd.jpg', 1, 1, 1);
INSERT INTO `goods` VALUES (2462, '毛球', '一只毛茸茸的布偶猫，毛色为黑白相间。', '只', '100', '这只布偶猫非常活泼，喜欢在室内玩耍。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/4f36bb7d-c32d-4de1-9099-b49770422eba.jpg', 1, 1, 1);
INSERT INTO `goods` VALUES (2463, '小白', '一只毛色洁白如雪的布偶猫，非常可爱。', '只', '100', '这只布偶猫非常温顺，喜欢安静的环境。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/5b89ef36-2d7d-46e7-8c03-5249ca847b76.jpg', 1, 1, 1);
INSERT INTO `goods` VALUES (2464, '小黑', '一只黑色的布偶猫，毛色深邃。', '只', '100', '这只布偶猫非常聪明，喜欢探索新事物。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/07c28536-a04a-44a7-9e2c-06c5629a9e4c.jpg', 1, 1, 1);
INSERT INTO `goods` VALUES (2465, '小蓝', '一只蓝色的布偶猫，毛色鲜艳。', '只', '100', '这只布偶猫非常活泼，喜欢户外活动。', '2024-12-05 22:00:00', 'http://localhost:8092/pet/ee459183-7b36-4b3d-b566-8755c0efafb3.jpg', 1, 1, 1);

-- ----------------------------
-- Table structure for message
-- ----------------------------
DROP TABLE IF EXISTS `message`;
CREATE TABLE `message`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '消息ID',
  `send_user_id` bigint(20) NULL DEFAULT NULL COMMENT '发送用户ID',
  `accept_user_id` bigint(20) NULL DEFAULT NULL COMMENT '发送用户ID',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 37 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of message
-- ----------------------------
INSERT INTO `message` VALUES (36, 10, 1, '2024-12-02 11:11:34');

-- ----------------------------
-- Table structure for message_info
-- ----------------------------
DROP TABLE IF EXISTS `message_info`;
CREATE TABLE `message_info`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '消息详情ID',
  `info` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '内容',
  `message_id` bigint(20) NULL DEFAULT NULL COMMENT '聊天ID',
  `position` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '左边右边',
  `send_user_id` bigint(20) NULL DEFAULT NULL COMMENT '发送用户ID',
  `accept_user_id` bigint(20) NULL DEFAULT NULL COMMENT '发送用户ID',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 94 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of message_info
-- ----------------------------
INSERT INTO `message_info` VALUES (87, '你好', 36, 'right', 10, 1, '2024-12-02 11:11:34');
INSERT INTO `message_info` VALUES (88, '哈喽', 36, 'right', 10, 1, '2024-12-02 11:11:34');
INSERT INTO `message_info` VALUES (89, '在的', 36, 'left', 10, 1, '2024-12-02 11:11:34');
INSERT INTO `message_info` VALUES (90, '你好', 36, 'left', 10, 1, '2024-12-02 11:11:34');
INSERT INTO `message_info` VALUES (91, '这个怎么卖\n', 36, 'right', 10, 1, '2024-12-02 11:11:34');
INSERT INTO `message_info` VALUES (92, '200', 36, 'left', 10, 1, '2024-12-02 11:11:34');
INSERT INTO `message_info` VALUES (93, 'hahah', 36, 'left', 10, 1, '2024-12-02 11:11:34');

-- ----------------------------
-- Table structure for notice
-- ----------------------------
DROP TABLE IF EXISTS `notice`;
CREATE TABLE `notice`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '公告编号',
  `banner_img` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '公告图片',
  `content` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '公告内容',
  `info` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '公告简介',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `title` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '公告标题',
  `type` int(11) NULL DEFAULT NULL COMMENT '所属分类[0:普通,1:首页推荐]',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 113 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '公告信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of notice
-- ----------------------------
INSERT INTO `notice` VALUES (110, 'http://localhost:8092/pet/51fe2719-2d1a-49fa-8a28-84e39e64f3ba.png', '宠物公告\n\n尊敬的宠物主人及爱好者们：\n\n为了营造一个更加和谐、安全、健康的宠物生活环境，我们特此发布以下公告，请广大宠物主人及爱好者们仔细阅读并共同遵守。\n\n一、宠物养护规范\n\n请确保您的宠物已接受必要的疫苗接种和驱虫治疗，以保障宠物及他人的健康。\n\n宠物外出时，请使用牵引绳或宠物笼，避免宠物走失或发生意外。\n\n宠物应保持清洁，定期洗澡、修剪毛发，以减少寄生虫和细菌的滋生。\n\n宠物粪便请及时清理，保持公共环境的卫生。\n\n二、社区宠物管理\n\n在社区内，请遵守社区规定，禁止在禁止宠物的区域饲养宠物。\n\n宠物吠叫时，请及时安抚或制止，以免影响他人休息。\n\n宠物之间发生争斗时，请主人及时介入，防止事态扩大。\n\n三、宠物领养与救助\n\n鼓励大家以领养代替购买，为流浪宠物提供一个温暖的家。\n\n如发现受伤或流浪宠物，请及时联系当地宠物救助机构或志愿者进行救助。\n\n四、宠物活动与信息\n\n我们将定期举办宠物交流活动，为宠物主人提供分享经验和互动的平台。\n\n请关注我们的官方渠道，获取更多关于宠物养护、健康、活动等方面的信息。\n\n感谢大家对我们工作的支持与配合。让我们携手努力，为宠物创造一个更加美好的生活环境！\n\n此致\n敬礼！\n\n[发布单位名称]\n[发布日期]', '为了营造一个更加和谐、安全、健康的宠物生活环境，我们特此发布以下公告，请广大宠物主人及爱好者们仔细阅读并共同遵守。', '2024-12-03 14:16:24', '宠物领养条例', 1);
INSERT INTO `notice` VALUES (111, 'http://localhost:8092/pet/ae26a406-dfbf-4860-be04-a726e3bd1086.jpg', '为了回馈广大顾客长期以来对我店的支持与厚爱，我店决定推出一系列针对会员的专属福利活动。现将有关事项公告如下：\n\n一、活动内容\n\n1.积分兑换:凡本店会员均可通过消费累计积分,积分可用于兑换店内商品或服务。\n\n2.生日特权:在会员生日当月,可享受一次免费的基础宠物美容服务及小礼物一份。\n\n3.专属折扣:会员购买指定商品或服务时,可享受额外折扣优惠。\n\n4.优先预约:会员享有预约宠物美容、寄养等服务的优先权。\n\n二、参与资格\n\n凡是在本店注册并完成会员认证的顾客,自动成为我店会员,即可参与以上所有福利活动。\n\n三、活动时间\n\n本次活动自XXXX年XX月XX日起至XXXX年XX月XX日止。\n\n四、注意事项\n\n1.会员积分将于每笔消费后的次日更新。\n\n2.生日特权需提前一周预约,并提供有效身份证明。\n\n3.专属折扣及优先预约的详细规则请咨询店员或参见店内告示。\n\n4.本店保留对活动的最终解释权。\n\n特此公告。\n\nXX宠物店\n\nXXXX年XX月XX日', '为了回馈广大顾客长期以来对我店的支持与厚爱，我店决定推出一系列针对会员的专属福利活动。现将有关事项公告如下：', '2024-12-03 14:18:13', '关于宠物店会员专属福利的公告', 1);
INSERT INTO `notice` VALUES (112, 'http://localhost:8092/pet/5b288ecf-016b-4e85-95ad-c7e78bb4b426.png', '为庆祝双12购物狂欢节，我店特别推出一系列优惠活动，为广大爱宠家庭提供更多选择与惊喜。现将有关事项公告如下：\n\n一、活动内容\n\n1.折扣优惠:活动期间,所有宠物商品享受8折优惠。\n\n2.买赠活动:购买指定宠物食品,即赠送精美宠物玩具一个。\n\n3.满减促销:单笔消费满XXX元,立减XX元。\n\n4.幸运抽奖:每消费满XXX元,即可参与一次抽奖,奖品包括宠物推车、高级宠物窝等。\n\n二、活动时间\n\n本次活动自XXXX年XX月XX日起至XXXX年XX月XX日止。\n\n三、注意事项\n\n1.活动商品数量有限,售完即止。\n\n2.买赠活动及抽奖活动的详细规则请咨询店员或参见店内告示。\n\n3.本店保留对活动的最终解释权。\n\n特此公告。\n\nXX宠物店\n\nXXXX年XX月XX日', '为庆祝双12购物狂欢节，我店特别推出一系列优惠活动，为广大爱宠家庭提供更多选择与惊喜。', '2024-12-03 14:19:16', '关于双12大优惠宠物售卖活动的公告', 0);

-- ----------------------------
-- Table structure for order_detail
-- ----------------------------
DROP TABLE IF EXISTS `order_detail`;
CREATE TABLE `order_detail`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `good_id` bigint(20) NULL DEFAULT NULL COMMENT '商品ID',
  `num` int(20) NULL DEFAULT NULL COMMENT '数量',
  `order_id` bigint(20) NULL DEFAULT NULL COMMENT '订单ID',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 75 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '订单详情表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of order_detail
-- ----------------------------
INSERT INTO `order_detail` VALUES (67, 2449, 1, 53, '2024-12-03 16:51:24');
INSERT INTO `order_detail` VALUES (68, 2431, 1, 54, '2024-12-03 17:29:29');
INSERT INTO `order_detail` VALUES (69, 2449, 1, 55, '2024-12-04 16:34:32');
INSERT INTO `order_detail` VALUES (70, 2436, 1, 55, '2024-12-04 16:34:32');
INSERT INTO `order_detail` VALUES (71, 2440, 1, 56, '2024-12-05 13:57:59');
INSERT INTO `order_detail` VALUES (72, 2454, 1, 56, '2024-12-05 13:57:59');
INSERT INTO `order_detail` VALUES (73, 2427, 1, 56, '2024-12-05 13:57:59');
INSERT INTO `order_detail` VALUES (74, 2441, 1, 57, '2024-12-05 14:03:58');

-- ----------------------------
-- Table structure for orders
-- ----------------------------
DROP TABLE IF EXISTS `orders`;
CREATE TABLE `orders`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `order_no` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '订单编号',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `total_price` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '总价',
  `status` int(10) NULL DEFAULT NULL COMMENT '订单状态[0:代付款,1:待发货,2:已发货,3:已完成,4:已退单]',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户ID',
  `address` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '收货地址',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 58 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '订单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of orders
-- ----------------------------
INSERT INTO `orders` VALUES (53, 'f8457065-3dff-44', '2024-12-03 16:51:24', '100', 3, 10, '湖南长沙1');
INSERT INTO `orders` VALUES (54, 'e2c1bd62-a398-4b', '2024-12-03 17:29:28', '100', 2, 10, '湖南长沙1');
INSERT INTO `orders` VALUES (55, '91c851ed-92ac-48', '2024-12-04 16:34:31', '200.00', 3, 10, '湖南长沙1');
INSERT INTO `orders` VALUES (56, 'bbebeab2-ef2d-45', '2024-12-05 13:57:59', '300.00', 1, 10, '湖南长沙1');
INSERT INTO `orders` VALUES (57, 'ed2b4905-3d2f-47', '2024-12-05 14:03:57', '100', 0, 10, '湖南长沙1');

-- ----------------------------
-- Table structure for type
-- ----------------------------
DROP TABLE IF EXISTS `type`;
CREATE TABLE `type`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `type_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '分类名称',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '宠物分类表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of type
-- ----------------------------
INSERT INTO `type` VALUES (1, '布偶猫', '2024-12-02 15:53:45');
INSERT INTO `type` VALUES (2, '蓝猫', '2024-12-02 15:53:45');
INSERT INTO `type` VALUES (3, '银渐层', '2024-12-02 15:53:45');
INSERT INTO `type` VALUES (4, '金渐层', '2024-12-02 15:53:45');
INSERT INTO `type` VALUES (5, '无毛猫', '2024-12-02 15:53:45');
INSERT INTO `type` VALUES (11, '金毛', '2024-12-02 15:53:45');
INSERT INTO `type` VALUES (12, '哈士奇', '2024-12-02 15:53:45');
INSERT INTO `type` VALUES (13, '阿拉斯加', '2024-12-02 15:53:45');
INSERT INTO `type` VALUES (14, '边牧', '2024-12-02 15:53:45');

-- ----------------------------
-- Table structure for user_collect
-- ----------------------------
DROP TABLE IF EXISTS `user_collect`;
CREATE TABLE `user_collect`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `good_id` bigint(20) NULL DEFAULT NULL COMMENT '商品ID',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户ID',
  `create_time` datetime(0) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 33 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户收藏表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_collect
-- ----------------------------
INSERT INTO `user_collect` VALUES (31, 2461, 10, '2024-12-03 15:52:55');
INSERT INTO `user_collect` VALUES (32, 2431, 10, '2024-12-05 14:03:34');

-- ----------------------------
-- Table structure for users
-- ----------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户名',
  `pass_word` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '密码',
  `address` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '收货地址',
  `nick_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '昵称',
  `head_img` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '头像',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of users
-- ----------------------------
INSERT INTO `users` VALUES (10, 'azhou', 'azhou', '湖南长沙1', 'azhou123', 'https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2022-05-09/f2623747-22cd-4faa-8c37-bf53f88fe34d_2.png', '2024-12-01 16:19:44');
INSERT INTO `users` VALUES (13, 'aneng', '123', '山东枣庄', 'aneng', 'https://code-graden-server-dev.oss-cn-beijing.aliyuncs.com/2022-05-09/f2623747-22cd-4faa-8c37-bf53f88fe34d_2.png', '2024-12-01 16:19:44');

SET FOREIGN_KEY_CHECKS = 1;
