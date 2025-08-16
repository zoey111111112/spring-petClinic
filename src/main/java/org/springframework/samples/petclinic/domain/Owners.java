package org.springframework.samples.petclinic.domain;

import lombok.Data;
import org.springframework.samples.petclinic.model.BaseEntity;

/**
 *
 * @TableName owners
 */
@Data
public class Owners extends BaseEntity {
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
}
