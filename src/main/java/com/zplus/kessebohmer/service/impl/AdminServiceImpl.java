package com.zplus.kessebohmer.service.impl;

import com.zplus.kessebohmer.configuration.RandomNumberGenerator;
import com.zplus.kessebohmer.configuration.SmsPanel;
import com.zplus.kessebohmer.dao.AdminDao;
import com.zplus.kessebohmer.dto.req.*;
import com.zplus.kessebohmer.dto.res.AdminForgotPassResDto;
import com.zplus.kessebohmer.dto.res.AdminLoginResDto;
import com.zplus.kessebohmer.dto.res.AdminResDto;
import com.zplus.kessebohmer.model.AdminMaster;
import com.zplus.kessebohmer.service.AdminMasterService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Optional;
@Service
public class AdminServiceImpl implements AdminMasterService {

    @Autowired
    private AdminDao adminDao;

    @Override
    public Boolean createAdminMaster(AdminReqDto adminReqDto) {
        AdminMaster adminMaster = new AdminMaster();

        BeanUtils.copyProperties(adminReqDto, adminMaster);


        try {
            adminDao.save(adminMaster);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Boolean updateAdminMaster(AdminReqDto adminReqDto) {
        AdminMaster adminMaster = new AdminMaster();

        adminMaster.setAdminId(adminReqDto.getAdminId());
        BeanUtils.copyProperties(adminReqDto, adminMaster);

        try {
            adminDao.save(adminMaster);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List getAllAdminMaster() {
        return adminDao.findAll();

    }

    @Override
    public AdminResDto editAdminMaster(String adminId) {
        AdminResDto adminResDto = new AdminResDto();
        try {
            Optional<AdminResDto> contributorAddressMasterResDto1 = adminDao.getByAdminId(adminId);
            contributorAddressMasterResDto1.ifPresent(settingMaster -> BeanUtils.copyProperties(settingMaster, adminResDto));
            return adminResDto;
        } catch (Exception e) {
            e.printStackTrace();
            return adminResDto;
        }
    }

    @Override
    public List getActiveAdminMaster() {
        return adminDao.findAllByStatus("Active");

    }

    @Override
    public Boolean deleteAdminDetails(String adminId) {
        try {
            adminDao.deleteByAdminId(adminId);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public AdminLoginResDto adminLogin(AdminLoginReqDto adminLoginReqDto) {

        AdminLoginResDto adminLoginResDto = new AdminLoginResDto();

        AdminMaster adminMaster =adminDao.findByMobileNoOrEmailId(adminLoginReqDto.getUserName(),adminLoginReqDto.getUserName());
        if (adminMaster == null) {
            adminLoginResDto.setMessage("Mobile Number Or Email not exists");
            adminLoginResDto.setResponseCode(HttpStatus.BAD_REQUEST.value());
            return adminLoginResDto;
        }
        if (adminMaster.getMobileNo().equalsIgnoreCase(adminLoginReqDto.getUserName()) ||adminMaster.getEmailId().equalsIgnoreCase(adminLoginReqDto.getUserName())) {

            if (adminMaster.getPassword().equals(adminLoginReqDto.getPassword())) {

                if (adminMaster.getStatus().equals("Active")) {

                    adminLoginResDto.setMessage("Login Successfully");
                    adminLoginResDto.setResponseCode(HttpStatus.OK.value());
                    BeanUtils.copyProperties(adminMaster ,adminLoginResDto);
                    return adminLoginResDto;
                } else {
                    adminLoginResDto.setMessage("Inactive User");
                    adminLoginResDto.setResponseCode(HttpStatus.BAD_REQUEST.value());
                    return adminLoginResDto;
                }
            } else {
                adminLoginResDto.setMessage("Wrong Password");
                adminLoginResDto.setResponseCode(HttpStatus.BAD_REQUEST.value());
                return adminLoginResDto;
            }
        } else {
            adminLoginResDto.setMessage("Mobile Number Or EmailId Not  Found");
            adminLoginResDto.setResponseCode(HttpStatus.BAD_REQUEST.value());
            return adminLoginResDto;
        }
        }




//        AdminLoginResDto adminLoginResDto = new AdminLoginResDto();
//
//        AdminMaster adminMaster = adminDao.findByEmailIdOrMobileNo(adminLoginReqDto.getUserName(),adminLoginReqDto.getUserName());
//        if (adminMaster != null) {
//            adminLoginResDto.setMessage("Mobile Number or emailId not exists");
//            adminLoginResDto.setResponseCode(HttpStatus.BAD_REQUEST.value());
//            return adminLoginResDto;
//        }
//        if (adminMaster.getEmailId().equalsIgnoreCase(adminLoginReqDto.getUserName())||adminMaster.getMobileNo().equalsIgnoreCase(adminLoginReqDto.getUserName())) {
//
//            if (adminMaster.getPassword().equals(adminLoginReqDto.getPassword())) {
//
//                if (adminMaster.getStatus().equals("Active")) {
//
//                    adminLoginResDto.setMessage("Login Successfully");
//                    adminLoginResDto.setResponseCode(HttpStatus.OK.value());
//                    BeanUtils.copyProperties(adminMaster, adminLoginResDto);
//                    return adminLoginResDto;
//                } else {
//                    adminLoginResDto.setMessage("Inactive User");
//                    adminLoginResDto.setResponseCode(HttpStatus.BAD_REQUEST.value());
//                    return adminLoginResDto;
//                }
//            } else {
//                adminLoginResDto.setMessage("Wrong Password");
//                adminLoginResDto.setResponseCode(HttpStatus.BAD_REQUEST.value());
//                return adminLoginResDto;
//            }
//        } else {
//            adminLoginResDto.setMessage(" EmailId Not Found");
//            adminLoginResDto.setResponseCode(HttpStatus.BAD_REQUEST.value());
//            return adminLoginResDto;
//        }
//    }

    @Override
    public AdminForgotPassResDto forgotPassword(AdminForgotPasswordReqDto adminForgotPasswordReqDto) throws IOException, NoSuchAlgorithmException, KeyManagementException {
        AdminMaster adminMaster = adminDao.findAllByEmailId(adminForgotPasswordReqDto.getEmailId());
        if (adminMaster != null) {
            Integer otp = RandomNumberGenerator.getNumber();
            System.out.println("otp " + otp);

//            Integer flag = adminDao.updateOtp(adminMaster.getAdminId(), otp);

//            System.out.println("flag" + flag);

            AdminForgotPassResDto adminForgotPassResDto = new AdminForgotPassResDto();

            String sms = "verification OTP code " + otp;
            SmsPanel.sendSms(adminMaster.getEmailId(), sms);
            adminForgotPassResDto.setFlag(true);
            adminForgotPassResDto.setAdminId(adminMaster.getAdminId());
            return adminForgotPassResDto;
        } else {
            AdminForgotPassResDto adminForgotPassResDto = new AdminForgotPassResDto();
            adminForgotPassResDto.setFlag(false);
            return adminForgotPassResDto;
        }
    }

    @Override
    public AdminForgotPassResDto validateOtp(AdminValidateOtpReqDto adminValidateOtpReqDto) {
        AdminMaster adminMaster = new AdminMaster();
        try {
            Optional<AdminMaster> adminMaster1 = adminDao.findById(adminValidateOtpReqDto.getAdminId());
            adminMaster1.ifPresent(settingMaster -> BeanUtils.copyProperties(settingMaster, adminMaster));
        } catch (Exception e) {
            e.printStackTrace();
        }

        AdminForgotPassResDto customerForgotPassResDto = new AdminForgotPassResDto();

        if (adminValidateOtpReqDto.getOtp().equals(adminMaster.getOtp())) {
            customerForgotPassResDto.setFlag(true);
            customerForgotPassResDto.setAdminId(adminMaster.getAdminId());
            return customerForgotPassResDto;
        } else {
            customerForgotPassResDto.setFlag(false);
            customerForgotPassResDto.setAdminId(adminMaster.getAdminId());
            return customerForgotPassResDto;
        }
    }

    @Override
    public Boolean changePassword(AdminChangePasswordReqDto adminChangePasswordReqDto) {
//        Integer adminId = adminDao.adminChangePassword(adminChangePasswordReqDto.getAdminId(), adminChangePasswordReqDto.getPassword());
       AdminMaster adminMaster=adminDao.findByAdminIdAndPassword(adminChangePasswordReqDto.getAdminId(), adminChangePasswordReqDto.getPassword());

        if (adminMaster == null) {
            return false;
        } else {
            return true;
        }
    }
}

