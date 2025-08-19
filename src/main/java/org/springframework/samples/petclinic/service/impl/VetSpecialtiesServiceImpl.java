package org.springframework.samples.petclinic.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.samples.petclinic.domain.VetSpecialties;
import org.springframework.samples.petclinic.service.VetSpecialtiesService;
import org.springframework.samples.petclinic.mapper.VetSpecialtiesMapper;
import org.springframework.stereotype.Service;

/**
* @author yangyueqing
* @description 针对表【vet_specialties】的数据库操作Service实现
* @createDate 2025-08-16 23:32:35
*/
@Service
public class VetSpecialtiesServiceImpl extends ServiceImpl<VetSpecialtiesMapper, VetSpecialties>
    implements VetSpecialtiesService{

}




