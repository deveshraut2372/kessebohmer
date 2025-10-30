package com.zplus.kessebohmer.service.impl;//package com.zplus.service.impl;
//
//import com.zplus.dao.CareerPortalDao;
//import com.zplus.dto.req.CareerPortalReqDto;
//import com.zplus.dto.res.CareerPortalRes;
//import com.zplus.kessebohmer.model.CareerPortal;
//import com.zplus.service.CareerPortalService;
//import org.springframework.beans.BeanUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class CareerPortalServiceImpl implements CareerPortalService {
//
//    @Autowired
//    private CareerPortalDao careerPortalDao;
//
//    @Override
//    public Boolean createCareerPortal(CareerPortalReqDto careerPortalReqDto) {
//        CareerPortal careerPortal = new CareerPortal();
//
//        BeanUtils.copyProperties(careerPortalReqDto, careerPortal);
//
//        try {
//            careerPortalDao.save(careerPortal);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public Boolean updateCareerPortal(CareerPortalReqDto careerPortalReqDto) {
//         CareerPortal careerPortal = new CareerPortal();
//
//         careerPortal.setCareerId(careerPortalReqDto.getCareerId());
//        BeanUtils.copyProperties(careerPortalReqDto, careerPortal);
//
//        try {
//            careerPortalDao.save(careerPortal);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public List getAllCareerPortalMaster() {
//        return careerPortalDao.findAll();
//    }
//
//    @Override
//    public CareerPortalRes editCareerPortalMaster(Integer careerId) {
//        CareerPortalRes careerPortalRes=new CareerPortalRes();
//        try {
//            Optional<CareerPortalRes> careerPortalRes1=careerPortalDao.getByCareerId(careerId);
//            careerPortalRes1.ifPresent(settingMaster -> BeanUtils.copyProperties(settingMaster, careerPortalRes));
//            return careerPortalRes;
//        }
//        catch (Exception e) {
//            e.printStackTrace();
//            return careerPortalRes;
//        }
//    }
//
//    @Override
//    public List getActiveCareerPortalMaster() {
//        return careerPortalDao.findAllByStatus("Active");
//    }
//
//    @Override
//    public Boolean deleteCareerPortalMasterDetails(Integer careerId) {
//        try {
//            careerPortalDao.deleteByCareerId(careerId);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//}
