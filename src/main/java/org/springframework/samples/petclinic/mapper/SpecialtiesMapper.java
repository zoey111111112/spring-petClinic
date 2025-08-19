package org.springframework.samples.petclinic.mapper;


import org.apache.ibatis.annotations.Mapper;
import org.springframework.samples.petclinic.domain.Specialties;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author yangyueqing
* @description 针对表【specialties】的数据库操作Mapper
* @createDate 2025-08-16 23:32:09
* @Entity org.springframework.samples.petclinic.domain.Specialties
*/

@Mapper
public interface SpecialtiesMapper extends BaseMapper<Specialties> {

}




