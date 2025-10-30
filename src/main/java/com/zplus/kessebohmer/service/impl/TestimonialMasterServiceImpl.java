package com.zplus.kessebohmer.service.impl;//package com.zplus.service.impl;
//
//
//import com.zplus.dao.TestimonialDao;
//import com.zplus.dto.req.TestimonialMasterReqDto;
//import com.zplus.kessebohmer.model.TestimonialMaster;
//import com.zplus.service.TestimonialMasterService;
//import org.springframework.beans.BeanUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class TestimonialMasterServiceImpl implements TestimonialMasterService {
//
//    @Autowired
//    private TestimonialDao testimonialDao;
//
//    @Override
//    public Boolean saveTestimonial(TestimonialMasterReqDto testimonialMasterReqDto)
//    {
//
//        TestimonialMaster testimonialMaster = new TestimonialMaster();
//        BeanUtils.copyProperties(testimonialMasterReqDto, testimonialMaster);
//        testimonialMaster.setStatus("Active");
//        try {
//            testimonialDao.save(testimonialMaster);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public Boolean updateTestimonial(TestimonialMasterReqDto testimonialMasterReqDto) {
//
//        TestimonialMaster testimonialMaster = new TestimonialMaster();
//        BeanUtils.copyProperties(testimonialMasterReqDto, testimonialMaster);
//        testimonialMaster.setTestimonialId(testimonialMasterReqDto.getTestimonialId());
//
//        try {
//            testimonialDao.save(testimonialMaster);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public List<TestimonialMaster> getAllTestimonial() {
//
//        List<TestimonialMaster> testimonialMasterList=new ArrayList<>();
//        testimonialMasterList=testimonialDao.findAll();
//        return testimonialMasterList;
//    }
//
//    @Override
//    public List<TestimonialMaster> getAllActiveTestimonial() {
//
//        List<TestimonialMaster> testimonialMasterList=new ArrayList<>();
//        testimonialMasterList=testimonialDao.getAllActiveTestimonial();
//        return testimonialMasterList;
//    }
//
//    @Override
//    public TestimonialMaster getByTestimonialId(Integer testimonialId) {
//        TestimonialMaster testimonialMaster=new TestimonialMaster();
//
//        try
//        {
//            Optional<TestimonialMaster> testimonialMaster1=testimonialDao.findById(testimonialId);
//            testimonialMaster1.ifPresent(settingMaster -> BeanUtils.copyProperties(settingMaster,testimonialMaster));
//            return testimonialMaster;
//        }catch (Exception e)
//        {
//            e.printStackTrace();
//            return testimonialMaster;
//        }
//
//    }
//}
