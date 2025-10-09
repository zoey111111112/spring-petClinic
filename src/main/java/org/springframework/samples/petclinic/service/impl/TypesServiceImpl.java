package org.springframework.samples.petclinic.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.samples.petclinic.domain.PetType;
import org.springframework.samples.petclinic.service.TypesService;
import org.springframework.samples.petclinic.mapper.TypesMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author yangyueqing
* @description 针对表【types】的数据库操作Service实现
* @createDate 2025-08-16 23:32:29
*/
@Service
public class TypesServiceImpl extends ServiceImpl<TypesMapper, PetType>
    implements TypesService{

	@Override
	public List<PetType> findAllPetTypes() {
		return this.baseMapper.findAllPetTypes();
	}

}




