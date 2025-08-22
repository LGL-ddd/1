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

 Date: 25/07/2025 11:34:25
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for salary
-- ----------------------------
DROP TABLE IF EXISTS `salary`;
CREATE TABLE `salary`  (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '工资ID',
  `employee_id` int NOT NULL COMMENT '员工ID',
  `ym` varchar(7) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '年月(格式:YYYY-MM)',
  `base_salary` decimal(10, 2) NOT NULL COMMENT '基本工资',
  `bonus` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '奖金',
  `allowance` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '补贴',
  `insurance` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '社保总额',
  `tax` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '个税',
  `net_salary` decimal(10, 2) NOT NULL COMMENT '实发工资',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `idx_emp_month`(`employee_id` ASC, `ym` ASC) USING BTREE,
  CONSTRAINT `salary_ibfk_1` FOREIGN KEY (`employee_id`) REFERENCES `employee` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '工资表' ROW_FORMAT = Dynamic;

SET FOREIGN_KEY_CHECKS = 1;

