package org.springframework.samples.petclinic.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.samples.petclinic.domain.Visit;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author yangyueqing
* @description 针对表【visits】的数据库操作Mapper
* @createDate 2025-08-16 23:32:50
* @Entity org.springframework.samples.petclinic.domain.Visit
*/

@Mapper
public interface VisitsMapper extends BaseMapper<Visit> {

}




