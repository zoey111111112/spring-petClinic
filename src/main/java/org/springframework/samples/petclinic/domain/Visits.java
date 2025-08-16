package org.springframework.samples.petclinic.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;
import org.springframework.samples.petclinic.model.BaseEntity;

/**
 * 
 * @TableName visits
 */
@TableName(value ="visits")
@Data
public class Visits extends BaseEntity {
    /**
     * 
     */
    private Integer petId;

    /**
     * 
     */
    private Date visitDate;

    /**
     * 
     */
    private String description;
}