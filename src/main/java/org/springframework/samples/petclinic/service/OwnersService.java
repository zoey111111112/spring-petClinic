package org.springframework.samples.petclinic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.samples.petclinic.domain.Owner;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author yangyueqing
* @description 针对表【owners】的数据库操作Service
* @createDate 2025-08-16 23:21:04
*/
public interface OwnersService extends IService<Owner> {
	Owner getOwnerDetails(Integer ownerId);

	IPage<Owner> findByLastNameStartingWith(String lastName, int page, int size);

	boolean save(Owner owner);




}
