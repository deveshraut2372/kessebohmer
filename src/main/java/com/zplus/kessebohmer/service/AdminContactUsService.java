package com.zplus.kessebohmer.service;


import com.zplus.kessebohmer.dto.req.AdminContactUsReq;
import com.zplus.kessebohmer.model.AdminContactUsMaster;

import java.util.List;

public interface AdminContactUsService {


  Boolean admincreateContactUs(AdminContactUsReq adminContactUsReq);

  Boolean adminupdateContactUs(AdminContactUsReq adminContactUsReq);

  List getAllAdminContactUsMaster();

  AdminContactUsMaster editAdminContactUsMaster(String adminContactUsId);

  AdminContactUsMaster getActiveAdminContactUsMaster();

  Boolean deleteAdminContactMasterDetails(String adminContactUsId);
}
