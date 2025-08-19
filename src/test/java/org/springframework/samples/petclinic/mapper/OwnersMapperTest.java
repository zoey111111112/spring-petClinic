package org.springframework.samples.petclinic.mapper;


import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.samples.petclinic.PetClinicApplication;
import org.springframework.samples.petclinic.domain.Owner;
import org.junit.Test;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.Map;


@SpringBootTest
public class OwnersMapperTest {

	@Autowired
	private ApplicationContext applicationContext;

	@Test
	public void contextLoads() {
		// 获取所有Bean的名字
		String[] beanNames = applicationContext.getBeanDefinitionNames();
		for (String beanName : beanNames) {
			if (beanName.contains("Mapper")) {
				System.out.println(beanName);
			}
		}
	}
}
