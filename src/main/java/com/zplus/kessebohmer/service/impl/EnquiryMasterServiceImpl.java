package com.zplus.kessebohmer.service.impl;//package com.zplus.service.impl;
//
//
//import com.zplus.dao.EnquiryDao;
//import com.zplus.dto.req.EnquiryMasterReqDto;
//import com.zplus.dto.res.EnquiryResDto;
////import com.zplus.kessebohmer.model.EnquiryMaster;
////import com.zplus.kessebohmer.model.ServiceMaster;
//import com.zplus.service.EnquiryMasterService;
//import org.springframework.beans.BeanUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.mail.SimpleMailMessage;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.stereotype.Service;
//
//import java.util.Date;
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class EnquiryMasterServiceImpl implements EnquiryMasterService {
//
//    @Autowired
//    private EnquiryDao enquiryDao;
//
//    @Autowired
//    private JavaMailSender javaMailSender;
//
//
//    @Override
//    public Boolean createEnquiryMaster(EnquiryMasterReqDto enquiryMasterReqDto) {
//        EnquiryMaster enquiryMaster=new EnquiryMaster();
//        ServiceMaster serviceMaster=new ServiceMaster();
//
//        BeanUtils.copyProperties(enquiryMasterReqDto,enquiryMaster);
//
//        serviceMaster.setServiceId(enquiryMasterReqDto.getServiceId());
//        enquiryMaster.setServiceMaster(serviceMaster);
//        enquiryMaster.setStatus("Active");
//        enquiryMaster.setDate(new Date());
//
//        SimpleMailMessage simpleMailMessage= new SimpleMailMessage();
//        simpleMailMessage.setTo("kaleshubham689@gmail.com");
//        simpleMailMessage.setFrom("zplushrms@gmail.com");
//        simpleMailMessage.setSubject(enquiryMasterReqDto.getFullName()+" new contact ");
//        simpleMailMessage.setText("Name is -"+enquiryMasterReqDto.getFullName()+"\n"+"Mobile Number is -"+enquiryMasterReqDto.getPhoneNo()+"\n"+"  Email Id  is -"+enquiryMasterReqDto.getEmailId()+"\n Time -"+new Date());
//        javaMailSender.send(simpleMailMessage);
//
//
//        try {
//            enquiryDao.save(enquiryMaster);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public Boolean updateEnquiryMaster(EnquiryMasterReqDto enquiryMasterReqDto) {
//        EnquiryMaster enquiryMaster=new EnquiryMaster();
//        ServiceMaster serviceMaster=new ServiceMaster();
//
//        BeanUtils.copyProperties(enquiryMasterReqDto,enquiryMaster);
//
//        serviceMaster.setServiceId(enquiryMasterReqDto.getServiceId());
//        enquiryMaster.setEnquiryId(enquiryMasterReqDto.getEnquiryId());
//        enquiryMaster.setServiceMaster(serviceMaster);
//
//        enquiryMaster.setDate(new Date());
//        try {
//            enquiryDao.save(enquiryMaster);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public EnquiryResDto getByEnquiryId(Integer enquiryId) {
//        EnquiryResDto enquiryResDto=new EnquiryResDto();
//        try {
//            Optional<EnquiryResDto> enquiryResDto1=enquiryDao.getByEnquiryId(enquiryId);
//            enquiryResDto1.ifPresent(settingMaster -> BeanUtils.copyProperties(settingMaster, enquiryResDto));
//            return enquiryResDto;
//        }
//        catch (Exception e) {
//            e.printStackTrace();
//            return enquiryResDto;
//        }
//    }
//
//    @Override
//    public List getAllEnquiryMaster() {
//        return enquiryDao.findAll();
//    }
//
//    @Override
//    public Boolean deleteById(Integer enquiryId) {
//        Boolean flag=false;
//        try {
//            enquiryDao.deleteById(enquiryId);
//            flag=true;
//        }catch (Exception e)
//        {
//            e.printStackTrace();
//            flag=false;
//        }
//        return flag;
//    }
//}
