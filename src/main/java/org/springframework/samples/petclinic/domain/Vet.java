package org.springframework.samples.petclinic.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.samples.petclinic.model.BaseEntity;

/**
 *
 * @TableName vets
 */
@TableName(value ="vets")
@Data
public class Vet extends BaseEntity {
    /**
     *
     */
    private String firstName;

    /**
     *
     */
    private String lastName;
}
