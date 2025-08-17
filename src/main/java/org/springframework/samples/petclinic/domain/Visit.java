package org.springframework.samples.petclinic.domain;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;
import org.springframework.samples.petclinic.model.BaseEntity;

/**
 *
 * @TableName visits
 */
@TableName(value ="visits")
@Data
public class Visit extends BaseEntity {
    /**
     *
     */
    private Integer petId;

    /**
     *
     */
    private Date visitDate;

    /**
     *
     */
    private String description;

}
