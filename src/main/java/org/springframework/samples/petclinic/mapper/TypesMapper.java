package org.springframework.samples.petclinic.mapper;


import org.apache.ibatis.annotations.Mapper;
import org.springframework.samples.petclinic.domain.PetType;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author yangyueqing
* @description 针对表【types】的数据库操作Mapper
* @createDate 2025-08-16 23:32:29
* @Entity org.springframework.samples.petclinic.domain.PetType
*/

@Mapper
public interface TypesMapper extends BaseMapper<PetType> {

	/**
	 * 查询所有宠物类型
	 * @return 宠物类型列表
	 */
	List<PetType> findAllPetTypes();

}




