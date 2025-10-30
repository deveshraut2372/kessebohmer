package com.zplus.kessebohmer.service.impl;//package com.zplus.service.impl;
//
//import com.zplus.dao.CareerMasterDao;
//
//import com.zplus.dto.req.CareerMasterReqDto;
//import com.zplus.kessebohmer.model.CareerMaster;
//import com.zplus.service.CareerMasterService;
//import org.springframework.beans.BeanUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class CareerMasterServiceImpl implements CareerMasterService {
//
//    @Autowired
//    private CareerMasterDao careerMasterDao;
//
//
//    @Override
//    public Boolean createCareerMaster(CareerMasterReqDto careerMasterReqDto) {
//
//        CareerMaster careerMaster=new CareerMaster();
//        BeanUtils.copyProperties(careerMasterReqDto,careerMaster);
//
//        try
//        {
//            careerMasterDao.save(careerMaster);
//            return  true;
//        }catch (Exception e)
//        {
//            e.printStackTrace();
//            return  false;
//        }
//    }
//
//    @Override
//    public Boolean updateCareerMaster(CareerMasterReqDto careerMasterReqDto) {
//        CareerMaster careerMaster=new CareerMaster();
//        BeanUtils.copyProperties(careerMasterReqDto,careerMaster);
//        careerMaster.setCareerId(careerMasterReqDto.getCareerId());
//        try
//        {
//            careerMasterDao.save(careerMaster);
//            return  true;
//        }catch (Exception e)
//        {
//            e.printStackTrace();
//            return  false;
//        }
//    }
//
//    @Override
//    public List getAllCareerMaster() {
//        return careerMasterDao.findAll();
//    }
//
//    @Override
//    public List getActiveCareerMasterList() {
//        return careerMasterDao.findAllByStatus("Active");
//    }
//
//    @Override
//    public Boolean deleteCareerMasterDetails(Integer careerId) {
//        try
//        {
//            careerMasterDao.deleteById(careerId);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public CareerMaster getCareerMasterById(Integer careerId) {
//        CareerMaster careerMaster=new CareerMaster();
//
//        try
//        {
//            Optional<CareerMaster> careerMaster1=careerMasterDao.findById(careerId);
//            careerMaster1.ifPresent(settingMaster ->BeanUtils.copyProperties(settingMaster,careerMaster));
//            return careerMaster;
//        }catch (Exception e)
//        {
//            e.printStackTrace();
//            return careerMaster;
//        }
//
//    }
//}
