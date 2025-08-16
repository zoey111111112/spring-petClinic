package org.springframework.samples.petclinic.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.samples.petclinic.domain.Owners;
import org.springframework.samples.petclinic.service.OwnersService;
import org.springframework.samples.petclinic.mapper.OwnersMapper;
import org.springframework.stereotype.Service;

/**
* @author yangyueqing
* @description 针对表【owners】的数据库操作Service实现
* @createDate 2025-08-16 23:21:04
*/
@Service
public class OwnersServiceImpl extends ServiceImpl<OwnersMapper, Owners>
    implements OwnersService{

}




