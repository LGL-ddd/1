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

 Date: 25/07/2025 11:34:10
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for insurance_setting
-- ----------------------------
DROP TABLE IF EXISTS `insurance_setting`;
CREATE TABLE `insurance_setting`  (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '社保类型',
  `company_rate` decimal(5, 2) NOT NULL COMMENT '公司缴纳比例(%)',
  `personal_rate` decimal(5, 2) NOT NULL COMMENT '个人缴纳比例(%)',
  `min_base` decimal(10, 2) NULL DEFAULT NULL COMMENT '最低基数',
  `max_base` decimal(10, 2) NULL DEFAULT NULL COMMENT '最高基数',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '社保配置表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of insurance_setting
-- ----------------------------
INSERT INTO `insurance_setting` VALUES (1, '养老保险', 16.00, 8.00, 3000.00, 20000.00);
INSERT INTO `insurance_setting` VALUES (2, '医疗保险', 9.50, 2.00, 3000.00, 20000.00);
INSERT INTO `insurance_setting` VALUES (3, '失业保险', 0.50, 0.50, 3000.00, 20000.00);
INSERT INTO `insurance_setting` VALUES (4, '工伤保险', 0.20, 0.00, 3000.00, 20000.00);
INSERT INTO `insurance_setting` VALUES (5, '生育保险', 0.80, 0.00, 3000.00, 20000.00);
INSERT INTO `insurance_setting` VALUES (6, '住房公积金', 5.00, 5.00, 3000.00, 20000.00);

SET FOREIGN_KEY_CHECKS = 1;
