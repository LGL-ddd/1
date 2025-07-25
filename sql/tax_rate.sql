/*
 Navicat Premium Dump SQL

 Source Server         : student
 Source Server Type    : MySQL
 Source Server Version : 80036 (8.0.36)
 Source Host           : localhost:3306
 Source Schema         : finance

 Target Server Type    : MySQL
 Target Server Version : 80036 (8.0.36)
 File Encoding         : 65001

 Date: 25/07/2025 11:34:37
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for tax_rate
-- ----------------------------
DROP TABLE IF EXISTS `tax_rate`;
CREATE TABLE `tax_rate`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `min_income` decimal(10, 2) NOT NULL COMMENT '起征点',
  `max_income` decimal(10, 2) NULL DEFAULT NULL COMMENT '上限(NULL表示无上限)',
  `rate` decimal(5, 2) NOT NULL COMMENT '税率(%)',
  `quick_deduction` decimal(10, 2) NOT NULL COMMENT '速算扣除数',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '个税税率表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tax_rate
-- ----------------------------
INSERT INTO `tax_rate` VALUES (1, 0.00, 36000.00, 3.00, 0.00);
INSERT INTO `tax_rate` VALUES (2, 36000.00, 144000.00, 10.00, 2520.00);
INSERT INTO `tax_rate` VALUES (3, 144000.00, 300000.00, 20.00, 16920.00);
INSERT INTO `tax_rate` VALUES (4, 300000.00, 420000.00, 25.00, 31920.00);
INSERT INTO `tax_rate` VALUES (5, 420000.00, 660000.00, 30.00, 52920.00);
INSERT INTO `tax_rate` VALUES (6, 660000.00, 960000.00, 35.00, 85920.00);
INSERT INTO `tax_rate` VALUES (7, 960000.00, NULL, 45.00, 181920.00);

SET FOREIGN_KEY_CHECKS = 1;
