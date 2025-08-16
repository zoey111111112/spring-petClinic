package org.springframework.samples.petclinic.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.samples.petclinic.domain.Vets;
import org.springframework.samples.petclinic.service.VetsService;
import org.springframework.samples.petclinic.mapper.VetsMapper;
import org.springframework.stereotype.Service;

/**
* @author yangyueqing
* @description 针对表【vets】的数据库操作Service实现
* @createDate 2025-08-16 23:32:44
*/
@Service
public class VetsServiceImpl extends ServiceImpl<VetsMapper, Vets>
    implements VetsService{

}




