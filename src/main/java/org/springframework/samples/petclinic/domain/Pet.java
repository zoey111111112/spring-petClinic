package org.springframework.samples.petclinic.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import java.util.List;

import lombok.Data;
import org.springframework.samples.petclinic.model.BaseEntity;

/**
 *
 * @TableName pets
 */
@TableName(value ="pets")
@Data
public class Pet extends BaseEntity {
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

	/**
	 * 每个宠物的探访记录
	 */
	private List<Visit> visitList;

	public void addVisit(Visit visit) {
		getVisitList().add(visit);
	}
}
