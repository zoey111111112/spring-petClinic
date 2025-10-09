package org.springframework.samples.petclinic.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 *
 * @TableName vet_specialties
 */
@TableName(value ="vet_specialties")
@Data
public class VetSpecialties {
	@TableId(type = IdType.AUTO)
	private Integer id; // 或者 Long id，根据数据库字段类型
    /**
     *
     */
    private Integer vetId;

    /**
     *
     */
    private Integer specialtyId;
}
