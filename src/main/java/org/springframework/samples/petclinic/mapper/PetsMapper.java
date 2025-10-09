package org.springframework.samples.petclinic.mapper;


import org.apache.ibatis.annotations.Mapper;
import org.springframework.samples.petclinic.domain.Pet;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author yangyueqing
* @description 针对表【pets】的数据库操作Mapper
* @createDate 2025-08-16 23:31:25
* @Entity org.springframework.samples.petclinic.domain.Pet
*/

@Mapper
public interface PetsMapper extends BaseMapper<Pet> {

	Pet findPetByName(String name);

	Pet findById(Integer id);

	void update(Pet pet);

//	void insert(Pet pet);

}




