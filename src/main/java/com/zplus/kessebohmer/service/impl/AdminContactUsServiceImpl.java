package com.zplus.kessebohmer.service.impl;

import com.zplus.kessebohmer.dao.AdminContactUsDao;
import com.zplus.kessebohmer.dto.req.AdminContactUsReq;

import com.zplus.kessebohmer.model.AdminContactUsMaster;
import com.zplus.kessebohmer.service.AdminContactUsService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class AdminContactUsServiceImpl implements AdminContactUsService {

  @Autowired
  private AdminContactUsDao adminContactUsDao;


  @Override
  public Boolean admincreateContactUs(AdminContactUsReq adminContactUsReq) {
    AdminContactUsMaster adminContactUsMaster=new AdminContactUsMaster();

    BeanUtils.copyProperties(adminContactUsReq, adminContactUsMaster);
    adminContactUsMaster.setStatus("Active");
    adminContactUsMaster.setDate(new Date().toString());


    try {
      List list=new ArrayList();
      list=adminContactUsDao.findAll();
      adminContactUsDao.deleteAll(list);
      adminContactUsDao.save(adminContactUsMaster);
      return true;
    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }
  }

  @Override
  public Boolean adminupdateContactUs(AdminContactUsReq adminContactUsReq) {
    AdminContactUsMaster adminContactUsMaster=new AdminContactUsMaster();
    BeanUtils.copyProperties(adminContactUsReq, adminContactUsMaster);
    adminContactUsMaster.setStatus("Active");
    adminContactUsMaster.setDate(new Date().toString());
    adminContactUsMaster.setAdminContactUsId(adminContactUsReq.getAdminContactUsId());

    try {
      adminContactUsDao.save(adminContactUsMaster);
      return true;
    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }
  }


  @Override
  public List getAllAdminContactUsMaster() {
    return adminContactUsDao.findAll();
  }


  @Override
  public AdminContactUsMaster editAdminContactUsMaster(String adminContactUsId) {
    AdminContactUsMaster adminContactUsMaster=new AdminContactUsMaster();

    try {
      Optional<AdminContactUsMaster> adminContactUsMaster1 = adminContactUsDao.findById(adminContactUsId);
      adminContactUsMaster1.ifPresent(settingMaster -> BeanUtils.copyProperties(settingMaster, adminContactUsMaster));
      return adminContactUsMaster;
    } catch (Exception e) {
      e.printStackTrace();
      return adminContactUsMaster;
    }
  }

  @Override
  public AdminContactUsMaster getActiveAdminContactUsMaster() {
    AdminContactUsMaster adminContactUsMaster=new AdminContactUsMaster();

    adminContactUsMaster=adminContactUsDao.findByStatus("Active");
    return adminContactUsMaster;
  }

  @Override
  public Boolean deleteAdminContactMasterDetails(String adminContactUsId) {
    Boolean flag = false;
    try {
      adminContactUsDao.deleteById(adminContactUsId);
      flag = true;
    } catch (Exception e) {
      e.printStackTrace();
      flag = false;
    }
    return flag;
  }
}
