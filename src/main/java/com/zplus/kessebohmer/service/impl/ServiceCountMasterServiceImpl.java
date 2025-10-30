package com.zplus.kessebohmer.service.impl;//package com.zplus.service.impl;
//
//
//import com.zplus.dao.ServiceCountMasterDao;
//import com.zplus.dto.req.ServiceCountMasterReqDto;
//import com.zplus.dto.res.ServiceCountMasterResDto;
//import com.zplus.kessebohmer.model.ServiceCountMaster;
//import com.zplus.service.ServiceCountMasterService;
//
//import org.springframework.beans.BeanUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class ServiceCountMasterServiceImpl implements ServiceCountMasterService {
//
//    @Autowired
//    private ServiceCountMasterDao serviceCountMasterDao;
//
//
//    @Override
//    public Boolean createserviceCountMaster(ServiceCountMasterReqDto serviceCountMasterReqDto) {
//
//        ServiceCountMaster serviceCountMaster=new ServiceCountMaster();
//        BeanUtils.copyProperties(serviceCountMasterReqDto,serviceCountMaster);
//
//        try
//        {
//            serviceCountMasterDao.save(serviceCountMaster);
//            return true;
//        }catch(Exception e)
//        {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public Boolean updateServiceCountMasterService(ServiceCountMasterReqDto serviceCountMasterReqDto) {
//
//        ServiceCountMaster serviceCountMaster=new ServiceCountMaster();
//        BeanUtils.copyProperties(serviceCountMasterReqDto,serviceCountMaster);
//        serviceCountMaster.setServiceCountId(serviceCountMasterReqDto.getServiceCountId());
//
//        try
//        {
//            serviceCountMasterDao.save(serviceCountMaster);
//            return true;
//        }catch(Exception e)
//        {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public List getAllServiceCountMaster() {
//        return serviceCountMasterDao.findAll();
//    }
//
//    @Override
//    public List getAllActiveServiceCountMaster() {
//
//        return serviceCountMasterDao.findAllByStatus("Active");
//    }
//
//    @Override
//    public ServiceCountMasterResDto getServiceCountMaster(Integer serviceCountId) {
//        ServiceCountMasterResDto serviceCountMasterResDto=new ServiceCountMasterResDto();
//
//        try
//        {
//            Optional<ServiceCountMasterResDto> serviceCountMasterResDto1=serviceCountMasterDao.getByserviceCountId(serviceCountId);
//            serviceCountMasterResDto1.ifPresent(settingMaster->BeanUtils.copyProperties(settingMaster,serviceCountMasterResDto));
//            return serviceCountMasterResDto;
//        }catch (Exception e){
//            e.printStackTrace();
//            return serviceCountMasterResDto;
//        }
//    }
//}
