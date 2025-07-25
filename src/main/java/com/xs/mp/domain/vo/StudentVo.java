package com.xs.mp.domain.vo;

//import io.swagger.annotations.ApiModel;
//import io.swagger.annotations.ApiModelProperty;
//import lombok.Data;
//
//@Data
//@ApiModel(description = "学生VO实体")
//public class StudentVo {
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
//
//    @ApiModelProperty("status")
//    private Integer status;
//}
//package com.xs.mp.domain.vo;


//不必理会
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "学生视图对象")
public class StudentVo {

    @Schema(description = "学生ID", example = "1001")
    private Integer id;

    @Schema(description = "学生姓名", example = "张三")
    private String name;

    @Schema(description = "学费余额（单位：元）", example = "5000")
    private Integer fee;

    @Schema(
            description = "学生状态（0-正常，1-退学）",
            example = "1",
            allowableValues = {"0", "1"},
            defaultValue = "1"
    )
    private Integer status;

    @Schema(
            description = "状态描述（根据status自动生成）",
            example = "正常",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    public String getStatusDesc() {
        return status == 0 ? "正常" : "退学";
    }
}