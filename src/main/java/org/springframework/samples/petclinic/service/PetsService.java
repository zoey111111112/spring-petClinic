package org.springframework.samples.petclinic.service;

import org.springframework.samples.petclinic.domain.Pet;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author yangyueqing
* @description 针对表【pets】的数据库操作Service
* @createDate 2025-08-16 23:31:25
*/
public interface PetsService extends IService<Pet> {

	Pet findPetByName(String name);

	Pet findById(Integer id);

	void update(Pet pet);


//	void insert(Pet pet);

}
