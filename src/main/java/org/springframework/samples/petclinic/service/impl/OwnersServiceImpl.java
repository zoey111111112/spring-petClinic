package org.springframework.samples.petclinic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.samples.petclinic.domain.Owner;
import org.springframework.samples.petclinic.service.OwnersService;
import org.springframework.samples.petclinic.mapper.OwnersMapper;
import org.springframework.stereotype.Service;

/**
* @author yangyueqing
* @description 针对表【owners】的数据库操作Service实现
* @createDate 2025-08-16 23:21:04
*/
@Service
public class OwnersServiceImpl extends ServiceImpl<OwnersMapper, Owner> implements OwnersService{

	@Autowired
	private OwnersMapper ownerMapper;

	public Owner getOwnerDetails(Integer ownerId) {
		return ownerMapper.findOwnerWithPetsAndVisits(ownerId);
	}

	public IPage<Owner> findByLastNameStartingWith(String lastName, int pageNum, int size) {
		Page<Owner> page = new Page<>(pageNum,size);
		return ownerMapper.selectOwnerPage(page, lastName);
	}

	@Override
	public boolean save(Owner owner) {
		if (owner.getId() == null) {
			return ownerMapper.insert(owner) > 0;
		} else {
			return ownerMapper.update(owner) > 0;
		}
	}
}




