package org.springframework.samples.petclinic.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.samples.petclinic.domain.Pets;
import org.springframework.samples.petclinic.service.PetsService;
import org.springframework.samples.petclinic.mapper.PetsMapper;
import org.springframework.stereotype.Service;

/**
* @author yangyueqing
* @description 针对表【pets】的数据库操作Service实现
* @createDate 2025-08-16 23:31:25
*/
@Service
public class PetsServiceImpl extends ServiceImpl<PetsMapper, Pets>
    implements PetsService{

}




