package org.springframework.samples.petclinic.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.samples.petclinic.domain.VetSpecialties;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author yangyueqing
* @description 针对表【vet_specialties】的数据库操作Mapper
* @createDate 2025-08-16 23:32:35
* @Entity org.springframework.samples.petclinic.domain.VetSpecialties
*/

@Mapper
public interface VetSpecialtiesMapper extends BaseMapper<VetSpecialties> {

}




