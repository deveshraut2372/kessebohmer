package com.zplus.kessebohmer.service.impl;//package com.zplus.service.impl;
//
//import com.zplus.dao.CareerApplyFormDao;
//import com.zplus.dto.req.CareerApplyFormReqDto;
//import com.zplus.kessebohmer.model.CareerApplyForm;
//import com.zplus.kessebohmer.model.CareerMaster;
//import com.zplus.service.CareerApplyFormService;
//import org.springframework.beans.BeanUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.mail.SimpleMailMessage;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.stereotype.Service;
//
//import java.util.ArrayList;
//import java.util.Date;
//import java.util.List;
//
//@Service
//public class CareerApplyFormServiceImpl implements CareerApplyFormService {
//
//    @Autowired
//    private CareerApplyFormDao careerApplyFormDao;
//
//    @Autowired
//    private JavaMailSender javaMailSender;
//
//
//    @Override
//    public Boolean createCareerApplyForm(CareerApplyFormReqDto careerApplyFormReqDto) {
//        CareerApplyForm careerApplyForm=new CareerApplyForm();
//        BeanUtils.copyProperties(careerApplyFormReqDto,careerApplyForm);
//        CareerMaster careerMaster=new CareerMaster();
//        careerMaster.setCareerId(careerApplyFormReqDto.getCareerId());
//        careerApplyForm.setCareerMaster(careerMaster);
//
//
//        SimpleMailMessage simpleMailMessage= new SimpleMailMessage();
//        simpleMailMessage.setTo("deveshraut2372000@gmail.com");
//        simpleMailMessage.setFrom("zplushrms@gmail.com");
//        simpleMailMessage.setSubject(careerApplyFormReqDto.getName()+" new contact ");
//        simpleMailMessage.setText("Name is -"+careerApplyFormReqDto.getName()+"\n"+"Mobile Number is -"+careerApplyFormReqDto.getContactNo()+"\n"+"  Email Id  is -"+careerApplyFormReqDto.getEmailId()+"\n Time -"+new Date());
//        javaMailSender.send(simpleMailMessage);
//
//
//
//        try
//        {
//            careerApplyFormDao.save(careerApplyForm);
//            return  true;
//        }catch (Exception e)
//        {
//            e.printStackTrace();
//            return  false;
//        }
//    }
//
//    @Override
//    public Boolean updateCareerApplyForm(CareerApplyFormReqDto careerApplyFormReqDto) {
//        CareerApplyForm careerApplyForm=new CareerApplyForm();
//        BeanUtils.copyProperties(careerApplyFormReqDto,careerApplyForm);
//        careerApplyForm.setCareerApplyFormId(careerApplyFormReqDto.getCareerApplyFormId());
//        CareerMaster careerMaster=new CareerMaster();
//        careerMaster.setCareerId(careerApplyFormReqDto.getCareerId());
//        careerApplyForm.setCareerMaster(careerMaster);
//
//        try
//        {
//            careerApplyFormDao.save(careerApplyForm);
//            return  true;
//        }catch (Exception e)
//        {
//            e.printStackTrace();
//            return  false;
//        }
//    }
//
//    @Override
//    public List getAllCareerApplyForm() {
//        return careerApplyFormDao.findAll();
//    }
//
//    @Override
//    public List getActiveCareerApplyForm() {
//        return careerApplyFormDao.findAllByStatus("Active");
//    }
//
//
//
//    @Override
//    public CareerApplyForm getCareerApplyFormById(Integer careerApplyFormId) {
//        CareerApplyForm careerApplyForm=new CareerApplyForm();
//        try
//        {
//            careerApplyForm=careerApplyFormDao.findById(careerApplyFormId).get();
//            return careerApplyForm;
//        }catch (Exception e)
//        {
//            e.printStackTrace();
//            return careerApplyForm;
//        }
//
//
//    }
//
//    @Override
//    public List<CareerApplyForm> getCareerApplyFormByCareerId(Integer careerId) {
//
//        List<CareerApplyForm> careerApplyFormList=new ArrayList<>();
//        try
//        {
//            careerApplyFormList=careerApplyFormDao.findAllByCareerMaster_careerId(careerId);
//            return  careerApplyFormList;
//        }catch (Exception e) {
//         e.printStackTrace();
//            return careerApplyFormList;
//        }
//    }
//
//
//}
