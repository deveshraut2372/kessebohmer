package com.zplus.kessebohmer.service.impl;//package com.zplus.service.impl;
//
//
//import com.zplus.dao.ServiceDao;
//import com.zplus.dto.req.ServiceReqDto;
//import com.zplus.dto.res.ServiceMasterRes;
//import com.zplus.kessebohmer.model.ServiceMaster;
//import com.zplus.service.ServiceMasterService;
//import org.springframework.beans.BeanUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class ServiceMasterImpl implements ServiceMasterService {
//
//    @Autowired
//    private ServiceDao serviceDao;
//
//    @Override
//    public Boolean createServiceMaster(ServiceReqDto serviceReqDto) {
//        ServiceMaster serviceMaster = new ServiceMaster();
//
//        BeanUtils.copyProperties(serviceReqDto, serviceMaster);
//
//        try {
//            serviceDao.save(serviceMaster);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public Boolean updateServiceMaster(ServiceReqDto serviceReqDto) {
//        ServiceMaster serviceMaster = new ServiceMaster();
//
//        serviceMaster.setServiceId(serviceReqDto.getServiceId());
//        BeanUtils.copyProperties(serviceReqDto, serviceMaster);
//
//        try {
//            serviceDao.save(serviceMaster);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public List getAllServiceMaster() {
//        return serviceDao.findAll();
//    }
//
//    @Override
//    public ServiceMasterRes editServiceMaster(Integer serviceId) {
//        ServiceMasterRes serviceMasterRes=new ServiceMasterRes();
//        try {
//            Optional<ServiceMasterRes> serviceMasterRes1=serviceDao.getByServiceId(serviceId);
//            serviceMasterRes1.ifPresent(settingMaster -> BeanUtils.copyProperties(settingMaster, serviceMasterRes));
//            return serviceMasterRes;
//        }
//        catch (Exception e) {
//            e.printStackTrace();
//            return serviceMasterRes;
//        }    }
//
//    @Override
//    public List getActiveServiceMaster() {
//        return serviceDao.findAllByStatus("Active");
//    }
//
//    @Override
//    public Boolean deleteServiceMasterDetails(Integer serviceId) {
//        try {
//            serviceDao.deleteByServiceId(serviceId);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//}
