package com.xs.mp.domain.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 
 * @TableName student
 */
//不必理会
@Data
@TableName(value ="student",autoResultMap = true)
public class Student {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 
     */
    private String name;

    @TableField("tuition_fee")
    private Integer fee;

    private Integer status;

    private String address;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Integer getFee() {
        return fee;
    }

    public Integer getStatus() {
        return status;
    }

    public void setFee(Integer fee) {
        this.fee = fee;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    /**
     * 
     */
    public Integer getId() {
        return id;
    }

    /**
     * 
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * 
     */
    public String getName() {
        return name;
    }

    /**
     * 
     */
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", fee=" + fee +
                ", status=" + status +
                ", address='" + address + '\'' +
                '}';
    }
}