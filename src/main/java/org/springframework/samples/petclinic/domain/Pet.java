package org.springframework.samples.petclinic.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Component;

/**
 *
 * @TableName pets
 */

@Data
@TableName("pets")
public class Pet {

	@TableId(type = IdType.AUTO)
	private Integer id; // 或者 Long id，根据数据库字段类型
    /**
     *
     */
    private String name;

    /**
     *
     */
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@JsonFormat(pattern = "yyyy-MM-dd")
    private Date birthDate;

    /**
     *
     */
    private Integer typeId;

    /**
     *
     */
    private Integer ownerId;

	/**
	 * 每个宠物的探访记录
	 */
	private List<Visit> visitList;

	public void addVisit(Visit visit) {
		getVisitList().add(visit);
	}
}
