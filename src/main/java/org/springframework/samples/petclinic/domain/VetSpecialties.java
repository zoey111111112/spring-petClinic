package org.springframework.samples.petclinic.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.samples.petclinic.model.BaseEntity;

/**
 * 
 * @TableName vet_specialties
 */
@TableName(value ="vet_specialties")
@Data
public class VetSpecialties extends BaseEntity {
    /**
     * 
     */
    private Integer vetId;

    /**
     * 
     */
    private Integer specialtyId;
}