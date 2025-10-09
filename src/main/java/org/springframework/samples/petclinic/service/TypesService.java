package org.springframework.samples.petclinic.service;

import org.springframework.samples.petclinic.domain.PetType;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author yangyueqing
* @description 针对表【types】的数据库操作Service
* @createDate 2025-08-16 23:32:29
*/
public interface TypesService extends IService<PetType> {

	List<PetType> findAllPetTypes();

}
