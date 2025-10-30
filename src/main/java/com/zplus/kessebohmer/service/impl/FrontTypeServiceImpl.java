package com.zplus.kessebohmer.service.impl;

import com.zplus.kessebohmer.dao.FooterDao;
import com.zplus.kessebohmer.dao.FrontTypeMasterDao;
import com.zplus.kessebohmer.dto.req.FooterMasterReqDto;
import com.zplus.kessebohmer.dto.req.FrontTypeReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FooterMaster;
import com.zplus.kessebohmer.model.FrontTypeMaster;
import com.zplus.kessebohmer.service.FrontTypeService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class FrontTypeServiceImpl implements FrontTypeService {

  @Autowired
  private FrontTypeMasterDao frontTypeMasterDao;


  @Override
  public Boolean deleteById(String frontTypeId) {
    try {
      frontTypeMasterDao.deleteById(frontTypeId);
      return true;
    }catch (Exception e)
    {
      e.printStackTrace();
      return false;
    }

  }

  @Override
  public List<FrontTypeMaster> getAllActiveFrontType() {
    return frontTypeMasterDao.findAllByStatus("Active");
  }

  @Override
  public FrontTypeMaster getByFrontType(String frontTypeId) {
    System.out.println(" frontTypeId=  "+frontTypeId.toString());
    FrontTypeMaster frontTypeMaster=new FrontTypeMaster();
    frontTypeMaster =frontTypeMasterDao.findById(frontTypeId).get();
    return frontTypeMaster;
  }

  @Override
  public List<FrontTypeMaster> getAllListfrontType() {
    List<FrontTypeMaster> frontTypeMasterList=frontTypeMasterDao.findAll();
    return frontTypeMasterList;
  }

  @Override
  public Message updateFrontType(FrontTypeReq frontTypeReq) {
    Message message = new Message();
    System.out.println(" frontTypeReq = "+frontTypeReq.toString());

    FrontTypeMaster frontTypeMaster=new FrontTypeMaster();
    frontTypeMaster=frontTypeMasterDao.findById(frontTypeReq.getFrontTypeId()).get();
//    BeanUtils.copyProperties(frontTypeReq,frontTypeMaster);
    frontTypeMaster.setOpeningType(frontTypeReq.getOpeningType());
    frontTypeMaster.setFrontType(frontTypeReq.getFrontType());
    frontTypeMaster.setFrontTypeImage(frontTypeReq.getFrontTypeImage());
    frontTypeMaster.setStatus(frontTypeReq.getStatus());
    frontTypeMaster.setDate(new Date().toString());

    try {
      frontTypeMasterDao.save(frontTypeMaster);
      message.setMessage("Record FrontType update successfully ");
      message.setFlag(true);
      return message;

    } catch (Exception e) {
      e.printStackTrace();
      message.setMessage("Record FrontType Does Not update ");
      message.setFlag(false);
      return message;
    }
  }

  @Override
  public Message saveFrontType(FrontTypeReq frontTypeReq) {
    Message message = new Message();

    FrontTypeMaster frontTypeMaster=new FrontTypeMaster();
    BeanUtils.copyProperties(frontTypeReq,frontTypeMaster);
    frontTypeMaster.setStatus("Active");
    frontTypeMaster.setDate(new Date().toString());

    try {
      frontTypeMasterDao.save(frontTypeMaster);
      message.setMessage("Record FrontType Save successfully ");
      message.setFlag(true);
      return message;

    } catch (Exception e) {
      e.printStackTrace();
      message.setMessage("Record FrontType Does Not Save ");
      message.setFlag(false);
      return message;
    }
  }

  @Override
  public List<FrontTypeMaster> getAllByOpenType(String openType) {
    List<FrontTypeMaster> frontTypeMasterList=new ArrayList<>();
    frontTypeMasterList=frontTypeMasterDao.findAllByOpeningType(openType);
    return frontTypeMasterList;
  }

}
