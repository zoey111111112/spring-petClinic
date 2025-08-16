package org.springframework.samples.petclinic.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.samples.petclinic.domain.Visits;
import org.springframework.samples.petclinic.service.VisitsService;
import org.springframework.samples.petclinic.mapper.VisitsMapper;
import org.springframework.stereotype.Service;

/**
* @author yangyueqing
* @description 针对表【visits】的数据库操作Service实现
* @createDate 2025-08-16 23:32:50
*/
@Service
public class VisitsServiceImpl extends ServiceImpl<VisitsMapper, Visits>
    implements VisitsService{

}




