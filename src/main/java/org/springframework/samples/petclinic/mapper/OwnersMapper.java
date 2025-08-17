package org.springframework.samples.petclinic.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.samples.petclinic.domain.Owner;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;




public interface OwnersMapper extends BaseMapper<Owner> {

//	Owner findOwnerWithPetsAndVisits(@Param("ownerId") Integer ownerId);
//
//	Page<Owner> selectOwnerPage(@Param("page") Page<Owner> page, @Param("lastName") String lastName);

}




