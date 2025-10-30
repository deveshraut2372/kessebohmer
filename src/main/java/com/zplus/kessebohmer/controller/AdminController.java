package com.zplus.kessebohmer.controller;


//import com.zplus.dto.req.*;
import com.zplus.kessebohmer.dto.req.*;
import com.zplus.kessebohmer.dto.res.AdminForgotPassResDto;
import com.zplus.kessebohmer.dto.res.AdminLoginResDto;
import com.zplus.kessebohmer.dto.res.AdminResDto;
import com.zplus.kessebohmer.service.AdminMasterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping(value = "/admin_master")
public class AdminController {

    @Autowired
    private AdminMasterService adminMasterService;

    @PostMapping
    public ResponseEntity createAdminMaster(@RequestBody AdminReqDto adminReqDto) {
        Boolean flag = adminMasterService.createAdminMaster(adminReqDto);
        if (Boolean.TRUE.equals(flag)) {
            return new ResponseEntity(flag, HttpStatus.CREATED);
        } else {
            return new ResponseEntity(flag, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping
    public ResponseEntity updateAdminMaster(@RequestBody AdminReqDto adminReqDto) {
        Boolean flag = adminMasterService.updateAdminMaster(adminReqDto);
        if (Boolean.TRUE.equals(flag)) {
            return new ResponseEntity(flag, HttpStatus.CREATED);
        } else {
            return new ResponseEntity(flag, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public ResponseEntity getAllAdminMaster() {
        List list = adminMasterService.getAllAdminMaster();
        return new ResponseEntity(list, HttpStatus.OK);
    }
    @GetMapping(value = "/editAdminMaster/{adminId}")
    public ResponseEntity editAdminMaster(@PathVariable String adminId) {
        AdminController editAdminMaster;
        AdminResDto adminResDto = adminMasterService.editAdminMaster(adminId);
        if (adminResDto != null) {
            return new ResponseEntity(adminResDto, HttpStatus.OK);
        } else {
            return new ResponseEntity(adminResDto, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping(value = "/getActiveList")
    public ResponseEntity getActiveAdminMaster()
    {
        List list = adminMasterService.getActiveAdminMaster();
        return new ResponseEntity(list,HttpStatus.OK);
    }
    @DeleteMapping("/deleteAdminDetails/{adminId}")
    private ResponseEntity deleteAdminDetails(@PathVariable String adminId) {
        Boolean flag = adminMasterService.deleteAdminDetails(adminId);
        return new ResponseEntity(flag, HttpStatus.OK);

    }
    @PostMapping(value = "/adminLogin")
    public ResponseEntity adminLogin(@RequestBody AdminLoginReqDto adminLoginReqDto) {
        AdminLoginResDto AdminLoginResDto = adminMasterService.adminLogin(adminLoginReqDto);
        return new ResponseEntity(AdminLoginResDto, HttpStatus.OK);
    }
    @PostMapping(value = "/forgotPassword")
    public ResponseEntity forgotPassword(@RequestBody AdminForgotPasswordReqDto adminForgotPasswordReqDto) throws NoSuchAlgorithmException, IOException, KeyManagementException {
        AdminForgotPassResDto adminForgotPassResDto=adminMasterService.forgotPassword(adminForgotPasswordReqDto);
        return new ResponseEntity(adminForgotPassResDto,HttpStatus.OK);
    }
    @PostMapping(value = "/validateotp")
    public ResponseEntity validateOtp(@RequestBody AdminValidateOtpReqDto adminValidateOtpReqDto)
    {
        AdminForgotPassResDto adminForgotPassResDto = adminMasterService.validateOtp(adminValidateOtpReqDto);
        return new ResponseEntity(adminForgotPassResDto,HttpStatus.OK);
    }
    @PostMapping(value = "/admin/changePassword")
    public ResponseEntity changePassword(@RequestBody AdminChangePasswordReqDto adminChangePasswordReqDto)
    {
        Boolean flag = adminMasterService.changePassword(adminChangePasswordReqDto);

        return new ResponseEntity(flag,HttpStatus.OK);

    }
}
