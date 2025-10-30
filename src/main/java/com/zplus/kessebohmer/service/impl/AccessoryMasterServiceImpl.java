package com.zplus.kessebohmer.service.impl;

import com.zplus.kessebohmer.dao.AccessoryMasterDao;
import com.zplus.kessebohmer.dto.req.AccessoryMasterReq;
import com.zplus.kessebohmer.dto.req.FooterMasterReqDto;
import com.zplus.kessebohmer.dto.req.GlassMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.AccessoryMaster;
import com.zplus.kessebohmer.model.FooterMaster;
import com.zplus.kessebohmer.model.GlassMaster;
import com.zplus.kessebohmer.service.AccessoryMasterService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class AccessoryMasterServiceImpl implements AccessoryMasterService {

  @Autowired
  private AccessoryMasterDao accessoryMasterDao;


  @Override
  public Message saveAccessoryMaster(AccessoryMasterReq accessoryMasterReq) {
    Message message = new Message();

    AccessoryMaster accessoryMaster=new AccessoryMaster();
    BeanUtils.copyProperties(accessoryMasterReq,accessoryMaster);
    accessoryMaster.setStatus("Active");
    accessoryMaster.setDate(new Date().toString());

    try {
      accessoryMasterDao.save(accessoryMaster);
      message.setMessage("Record  Save successfully ");
      message.setFlag(true);
      return message;
    } catch (Exception e) {
      e.printStackTrace();
      message.setMessage("Record Does Not Save ");
      message.setFlag(false);
      return message;
    }
  }

  @Override
  public Message updateAccessoryMaster(AccessoryMasterReq accessoryMasterReq) {
    Message message = new Message();

    AccessoryMaster accessoryMaster=new AccessoryMaster();
    BeanUtils.copyProperties(accessoryMasterReq,accessoryMaster);
    accessoryMaster.setAccessoryId(accessoryMasterReq.getAccessoryId());
    accessoryMaster.setStatus("Active");
    accessoryMaster.setDate(new Date().toString());

    try {
      accessoryMasterDao.save(accessoryMaster);
      message.setMessage("Record  Save successfully ");
      message.setFlag(true);
      return message;
    } catch (Exception e) {
      e.printStackTrace();
      message.setMessage("Record Does Not Save ");
      message.setFlag(false);
      return message;
    }
  }

  @Override
  public List<AccessoryMaster> getAllListAccessoryMaster() {
    return accessoryMasterDao.findAll();
  }

  @Override
  public AccessoryMaster getByAccessoryId(String accessoryId) {
    return accessoryMasterDao.findById(accessoryId).get();
  }

  @Override
  public List<AccessoryMaster> getAllActiveAccessoryes() {
    return accessoryMasterDao.findAllByStatus("Active");
  }

  @Override
  public Boolean deleteById(String accessoryId) {
    try {
      accessoryMasterDao.deleteById(accessoryId);
      return true;
    }catch (Exception e)
    {
      e.printStackTrace();
      return false;
    }
  }

  @Override
  public Boolean addFrameFrontData() {

    try
    {
      List<AccessoryMaster> accessoryMasterList=new ArrayList<>();
      accessoryMasterList=accessoryMasterDao.findAllByFrontType("FullFront");
      for (AccessoryMaster accessoryMaster : accessoryMasterList) {
        System.out.println("  accessoryMaster ="+accessoryMaster.toString());

        AccessoryMaster accessoryMaster1=new AccessoryMaster();
        BeanUtils.copyProperties(accessoryMaster,accessoryMaster1);
        accessoryMaster1.setAccessoryId(null);
        accessoryMaster1.setFrontType("FrameFront");
        accessoryMasterDao.save(accessoryMaster1);
      }

      return true;
    }catch (Exception e)
    {
      e.printStackTrace();
      return false;
    }
  }


}
