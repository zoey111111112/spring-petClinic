package org.springframework.samples.petclinic.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.samples.petclinic.domain.Specialties;
import org.springframework.samples.petclinic.service.SpecialtiesService;
import org.springframework.samples.petclinic.mapper.SpecialtiesMapper;
import org.springframework.stereotype.Service;

/**
* @author yangyueqing
* @description 针对表【specialties】的数据库操作Service实现
* @createDate 2025-08-16 23:32:09
*/
@Service
public class SpecialtiesServiceImpl extends ServiceImpl<SpecialtiesMapper, Specialties>
    implements SpecialtiesService{

}




