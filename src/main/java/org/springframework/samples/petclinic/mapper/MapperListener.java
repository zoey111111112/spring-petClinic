package org.springframework.samples.petclinic.mapper;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.SmartInitializingSingleton;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class MapperListener implements SmartInitializingSingleton {

	@Autowired
	private ApplicationContext applicationContext;

	@Override
	public void afterSingletonsInstantiated() {
		String[] beanNames = applicationContext.getBeanDefinitionNames();
		for (String beanName : beanNames) {
			if (beanName.toLowerCase().contains("mapper") || beanName.endsWith("Mapper")) {
				Object bean = applicationContext.getBean(beanName); // 此时获取是安全的
				System.out.println("Mapper Bean Found: " + beanName + " -> " + bean.getClass());
			}
		}
	}
}
