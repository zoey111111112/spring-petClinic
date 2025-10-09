package org.springframework.samples.petclinic.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.stereotype.Component;

/**
 *
 * @TableName types
 */

@Data
@TableName("types")
public class PetType {

	@TableId(type = IdType.AUTO)
	private Integer id; // 或者 Long id，根据数据库字段类型
    /**
     *
     */
    private String name;
}
