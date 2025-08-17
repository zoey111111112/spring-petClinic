package org.springframework.samples.petclinic.domain;

import lombok.Data;
import org.springframework.samples.petclinic.model.BaseEntity;

import java.util.List;

/**
 *
 * @TableName owners
 */
@Data
public class Owner extends BaseEntity {
    /**
     *
     */
    private String firstName;

    /**
     *
     */
    private String lastName;

    /**
     *
     */
    private String address;

    /**
     *
     */
    private String city;

    /**
     *
     */
    private String telephone;

	/**
	 * 关联的宠物列表
	 */
	private List<Pet> pets;

	public Pet getPet(Integer id) {
		for (Pet pet : getPets()) {
			if (!pet.isNew()) {
				Integer compId = pet.getId();
				if (compId.equals(id)) {
					return pet;
				}
			}
		}
		return null;
	}

		public Pet getPet(String name, boolean ignoreNew) {
		for (Pet pet : getPets()) {
			String compName = pet.getName();
			if (compName != null && compName.equalsIgnoreCase(name)) {
				if (!ignoreNew || !pet.isNew()) {
					return pet;
				}
			}
		}
		return null;
	}
}
