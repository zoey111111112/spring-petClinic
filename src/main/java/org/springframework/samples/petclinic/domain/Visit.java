package org.springframework.samples.petclinic.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

/**
 *
 * @TableName visits
 */
@TableName(value ="visits")
@Data
public class Visit  {
	@TableId(type = IdType.AUTO)
	private Integer id; // 或者 Long id，根据数据库字段类型
    /**
     *
     */
    private Integer petId;

    /**
     *
     */
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@JsonFormat(pattern = "yyyy-MM-dd")
    private Date visitDate;

    /**
     *
     */
    private String description;

}
