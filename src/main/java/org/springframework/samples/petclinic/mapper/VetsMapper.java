package org.springframework.samples.petclinic.mapper;


import org.apache.ibatis.annotations.Mapper;
import org.springframework.samples.petclinic.domain.Vet;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author yangyueqing
* @description 针对表【vets】的数据库操作Mapper
* @createDate 2025-08-16 23:32:44
* @Entity org.springframework.samples.petclinic.domain.Vet
*/
@Mapper
public interface VetsMapper extends BaseMapper<Vet> {

}




