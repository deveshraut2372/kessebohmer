package com.zplus.kessebohmer.service.impl;


import com.zplus.kessebohmer.dao.ContactUsDao;
import com.zplus.kessebohmer.dto.req.ContactUsReqDto;
import com.zplus.kessebohmer.model.ContactUsMaster;
import com.zplus.kessebohmer.service.ContactUsService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ContactUsServiceImpl implements ContactUsService {

    @Autowired
    private ContactUsDao contactUsDao;

    @Autowired
    private JavaMailSender javaMailSender;

    @Override
    public Boolean createContactUs(ContactUsReqDto contactUsReqDto) {
        com.zplus.kessebohmer.model.ContactUsMaster contactUsMaster = new ContactUsMaster();
        BeanUtils.copyProperties(contactUsReqDto, contactUsMaster);
        contactUsMaster.setStatus("Active");
        contactUsMaster.setDate(new Date().toString());


        SimpleMailMessage simpleMailMessage= new SimpleMailMessage();
        simpleMailMessage.setTo("kaleshubham689@gmail.com");
        simpleMailMessage.setFrom("zplushrms@gmail.com");
        simpleMailMessage.setSubject(contactUsReqDto.getUserfirstName()+" new contact ");
        simpleMailMessage.setText("Name is -"+contactUsReqDto.getUserfirstName()+"\n"+"Mobile Number is -"+contactUsReqDto.getContactNo()+"\n"+"  Email Id  is -"+contactUsReqDto.getUserEmail()+"\n Time -"+new Date().toString());
        javaMailSender.send(simpleMailMessage);


        try {
            contactUsDao.save(contactUsMaster);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Boolean updateContactUsMaster(ContactUsReqDto contactUsReqDto) {
        ContactUsMaster contactUsMaster = new ContactUsMaster();
        BeanUtils.copyProperties(contactUsReqDto, contactUsMaster);

        contactUsMaster.setContactId(contactUsReqDto.getContactId());
        contactUsMaster.setStatus("Active");
        contactUsMaster.setDate(new Date().toString());

        try {
            contactUsDao.save(contactUsMaster);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List getAllContactUsMaster() {
        return contactUsDao.findAll();
    }


    @Override
    public ContactUsMaster editContactUsMaster(String contactId) {
        ContactUsMaster contactUsMaster = new ContactUsMaster();
        try {
            Optional<ContactUsMaster> contactUsMasterOptional = contactUsDao.findById(contactId);
            contactUsMasterOptional.ifPresent(settingMaster -> BeanUtils.copyProperties(settingMaster, contactUsMaster));
            return contactUsMaster;
        } catch (Exception e) {
            e.printStackTrace();
            return contactUsMaster;
        }
    }

    @Override
    public List getActiveContactUsMaster() {
        return contactUsDao.findByStatus("Active");
    }

    @Override
    public Boolean deleteContactMasterDetails(String contactId) {
        Boolean flag = false;
        try {
            contactUsDao.deleteById(contactId);
            flag = true;
        } catch (Exception e) {
            e.printStackTrace();
            flag = false;
        }
        return flag;
    }
}
