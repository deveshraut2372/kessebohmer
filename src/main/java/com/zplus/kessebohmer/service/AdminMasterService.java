package com.zplus.kessebohmer.service;


//import com.zplus.dto.req.*;
import com.zplus.kessebohmer.dto.req.*;
import com.zplus.kessebohmer.dto.res.AdminForgotPassResDto;
import com.zplus.kessebohmer.dto.res.AdminLoginResDto;
import com.zplus.kessebohmer.dto.res.AdminResDto;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.List;

public interface AdminMasterService {
    Boolean createAdminMaster(AdminReqDto adminReqDto);

    Boolean updateAdminMaster(AdminReqDto adminReqDto);

    List getAllAdminMaster();

    AdminResDto editAdminMaster(String adminId);

    List getActiveAdminMaster();

    Boolean deleteAdminDetails(String adminId);

    AdminLoginResDto adminLogin(AdminLoginReqDto adminLoginReqDto);

    AdminForgotPassResDto forgotPassword(AdminForgotPasswordReqDto adminForgotPasswordReqDto) throws IOException, NoSuchAlgorithmException, KeyManagementException;

    AdminForgotPassResDto validateOtp(AdminValidateOtpReqDto adminValidateOtpReqDto);

    Boolean changePassword(AdminChangePasswordReqDto adminChangePasswordReqDto);
}
