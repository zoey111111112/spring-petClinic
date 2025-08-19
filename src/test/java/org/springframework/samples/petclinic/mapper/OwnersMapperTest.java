package org.springframework.samples.petclinic.mapper;


import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.samples.petclinic.domain.Owner;
import org.junit.Test;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;


@SpringBootTest
public class OwnersMapperTest {
//	@Autowired
//	private OwnersMapper ownersMapper;

	@Test
	public void testBaseMapper() {
		OwnersMapper mapper = new OwnersMapper() {
			@Override
			public Owner findOwnerWithPetsAndVisits(Integer ownerId) {
				return null;
			}

			@Override
			public Page<Owner> selectOwnerPage(Page<Owner> page, String lastName) {
				return null;
			}

			@Override
			public int insert(Owner entity) {
				return 0;
			}

			@Override
			public int deleteById(Serializable id) {
				return 0;
			}

			@Override
			public int deleteById(Owner entity) {
				return 0;
			}

			@Override
			public int deleteByMap(Map<String, Object> columnMap) {
				return 0;
			}

			@Override
			public int delete(Wrapper<Owner> queryWrapper) {
				return 0;
			}

			@Override
			public int deleteBatchIds(Collection<?> idList) {
				return 0;
			}

			@Override
			public int updateById(Owner entity) {
				return 0;
			}

			@Override
			public int update(Owner entity, Wrapper<Owner> updateWrapper) {
				return 0;
			}

			@Override
			public Owner selectById(Serializable id) {
				return null;
			}

			@Override
			public List<Owner> selectBatchIds(Collection<? extends Serializable> idList) {
				return null;
			}

			@Override
			public List<Owner> selectByMap(Map<String, Object> columnMap) {
				return null;
			}

			@Override
			public Long selectCount(Wrapper<Owner> queryWrapper) {
				return null;
			}

			@Override
			public List<Owner> selectList(Wrapper<Owner> queryWrapper) {
				return null;
			}

			@Override
			public List<Map<String, Object>> selectMaps(Wrapper<Owner> queryWrapper) {
				return null;
			}

			@Override
			public List<Object> selectObjs(Wrapper<Owner> queryWrapper) {
				return null;
			}

			@Override
			public <P extends IPage<Owner>> P selectPage(P page, Wrapper<Owner> queryWrapper) {
				return null;
			}

			@Override
			public <P extends IPage<Map<String, Object>>> P selectMapsPage(P page, Wrapper<Owner> queryWrapper) {
				return null;
			}
		};
		Owner owner = mapper.selectById(1); // 假设id=1存在
		System.out.println(owner);
	}

}
