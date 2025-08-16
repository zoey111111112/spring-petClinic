package org.springframework.samples.petclinic.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.samples.petclinic.model.BaseEntity;

/**
 * 
 * @TableName types
 */
@TableName(value ="types")
@Data
public class Types extends BaseEntity {
    /**
     * 
     */
    private String name;
}