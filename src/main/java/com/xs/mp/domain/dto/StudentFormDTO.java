//package com.xs.mp.domain.dto;

//import io.swagger.annotations.ApiModel;
//import io.swagger.annotations.ApiModelProperty;
//import lombok.Data;
//
//@Data
//@ApiModel(description = "学生单表实体")
//public class StudentFormDTO {
//
//    @ApiModelProperty("id")
//    private Integer id;
//
//    @ApiModelProperty("name")
//    private String name;
//
//    @ApiModelProperty("fee")
//    private Integer fee;
//
//    @ApiModelProperty("address")
//    private String address;
//
//    @ApiModelProperty("status")
//    private Integer status;
//
//}
//不必理会
package com.xs.mp.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "学生表单数据传输对象")
public class StudentFormDTO {

    @Schema(description = "学生ID", example = "1")
    private Integer id;

    @Schema(description = "学生姓名", example = "张三", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @Schema(description = "学费金额（单位：元）", example = "5000")
    private Integer fee;

    @Schema(description = "住址信息", example = "北京市海淀区")
    private String address;

    @Schema(
            description = "学生状态",
            example = "1",
            allowableValues = {"0", "1"},
            defaultValue = "1"
    )
    private Integer status;
}