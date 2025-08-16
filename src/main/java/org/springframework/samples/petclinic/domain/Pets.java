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
 * @TableName pets
 */
@TableName(value ="pets")
@Data
public class Pets extends BaseEntity {
    /**
     * 
     */
    private String name;

    /**
     * 
     */
    private Date birthDate;

    /**
     * 
     */
    private Integer typeId;

    /**
     * 
     */
    private Integer ownerId;
}