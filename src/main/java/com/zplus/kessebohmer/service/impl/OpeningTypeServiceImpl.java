package com.zplus.kessebohmer.service.impl;

import com.zplus.kessebohmer.dao.OpeningTypeMasterDao;
//import com.zplus.kessebohmer.dao.openingtypemasterdao;
import com.zplus.kessebohmer.dto.req.OpeningTypeReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.OpeningTypeMaster;
import com.zplus.kessebohmer.service.OpeningTypeService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class OpeningTypeServiceImpl implements OpeningTypeService {

  @Autowired
  private OpeningTypeMasterDao openingTypeMasterDao;


  @Override
  public Message saveOpeningType(OpeningTypeReq openingTypeReq) {
    Message message = new Message();

    OpeningTypeMaster openingTypeMaster=new OpeningTypeMaster();
    BeanUtils.copyProperties(openingTypeReq,openingTypeMaster);
    openingTypeMaster.setStatus("Active");
    openingTypeMaster.setDate(new Date().toString());

    try {
      openingTypeMasterDao.save(openingTypeMaster);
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
  public Message updateOpeningType(OpeningTypeReq openingTypeReq) {
    System.out.println("  openingTypeReq =="+openingTypeReq.toString());
    Message message = new Message();
    OpeningTypeMaster openingTypeMaster=new OpeningTypeMaster();
    BeanUtils.copyProperties(openingTypeMaster,openingTypeMaster);
    openingTypeMaster=openingTypeMasterDao.findById(openingTypeReq.getOpeningTypeId()).get();
    openingTypeMaster.setDate(new Date().toString());
    openingTypeMaster.setOpeningTypeImg(openingTypeReq.getOpeningTypeImg());
    openingTypeMaster.setOpeningImg2(openingTypeReq.getOpeningImg2());
    openingTypeMaster.setStatus(openingTypeReq.getStatus());
    openingTypeMaster.setOpeningTypeId(openingTypeReq.getOpeningTypeId());
    openingTypeMaster.setResultImg1(openingTypeReq.getResultImg1());
    openingTypeMaster.setResultImg2(openingTypeReq.getResultImg2());
    openingTypeMaster.setResultImg3(openingTypeReq.getResultImg3());
    openingTypeMaster.setResultNarrowImg1(openingTypeReq.getResultNarrowImg1());
    openingTypeMaster.setEtouchImage1(openingTypeReq.getEtouchImage1());
    openingTypeMaster.setEtouchImage2(openingTypeReq.getEtouchImage2());
    openingTypeMaster.setHeightMax(openingTypeReq.getHeightMax());
    openingTypeMaster.setHeightMin(openingTypeReq.getHeightMin());
    openingTypeMaster.setWidthMax(openingTypeReq.getWidthMax());
    openingTypeMaster.setWidthMin(openingTypeReq.getWidthMin());
    openingTypeMaster.setDescription(openingTypeReq.getDescription());

    try {
      openingTypeMasterDao.save(openingTypeMaster);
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
  public List<OpeningTypeMaster> getAllListOpeningTypeMaster() {
    return openingTypeMasterDao.findAll();
  }

  @Override
  public OpeningTypeMaster getByOpeningTypeByOpeningTypeId(String openingTypeId) {
    OpeningTypeMaster openingTypeMaster=new OpeningTypeMaster();
    openingTypeMaster=openingTypeMasterDao.findById(openingTypeId).get();
    return openingTypeMaster;
  }

  @Override
  public List<OpeningTypeMaster> getAllActiveOpenTypes() {
    return openingTypeMasterDao.findAllByStatus("Active");
  }

  @Override
  public Boolean deleteById(String openingTypeId) {
    try {
      openingTypeMasterDao.deleteById(openingTypeId);
      return true;
    }catch (Exception e)
    {
      e.printStackTrace();
      return false;
    }
  }



}




