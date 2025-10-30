package com.zplus.kessebohmer.service.impl;

import com.zplus.kessebohmer.dao.HeightWidthDao;
import com.zplus.kessebohmer.dto.req.HeightWidthMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.HeightWidthMaster;
import com.zplus.kessebohmer.service.HeightWidthMasterService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class HeightWidthMasterServiceImpl implements HeightWidthMasterService {

  @Autowired
  private HeightWidthDao heightWidthDao;


  @Override
  public HeightWidthMaster getByHeightId(String heightId) {
    return null;
  }

  @Override
  public Message saveHeightMaster(HeightWidthMasterReq heightWidthMasterReq) {
    Message message = new Message();

    HeightWidthMaster heightWidthMaster = new HeightWidthMaster();
    BeanUtils.copyProperties(heightWidthMasterReq, heightWidthMaster);
    heightWidthMaster.setStatus("Active");
    heightWidthMaster.setDate(new Date().toString());

    try {
      heightWidthDao.save(heightWidthMaster);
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
  public Message updateHeightMaster(HeightWidthMasterReq heightWidthMasterReq) {
    Message message = new Message();

    HeightWidthMaster heightWidthMaster = new HeightWidthMaster();
    BeanUtils.copyProperties(heightWidthMasterReq, heightWidthMaster);
    heightWidthMaster.setHeightMax(heightWidthMasterReq.getHeightMax());
    heightWidthMaster.setHeightMin(heightWidthMasterReq.getHeightMin());
    heightWidthMaster.setOpeningType(heightWidthMaster.getOpeningType());
    heightWidthMaster.setStatus(heightWidthMasterReq.getStatus());
    heightWidthMaster.setDate(new Date().toString());
    heightWidthMaster.setWidthMax(heightWidthMasterReq.getWidthMax());
    heightWidthMaster.setWidthMin(heightWidthMasterReq.getWidthMin());
    heightWidthMaster.setHeightWidthId(heightWidthMasterReq.getHeightWidthId());
    try {
      heightWidthDao.save(heightWidthMaster);
      message.setMessage("Record  Updated successfully ");
      message.setFlag(true);
      return message;
    } catch (Exception e) {
      e.printStackTrace();
      message.setMessage("Record Does Not Updated ");
      message.setFlag(false);
      return message;
    }
  }

  @Override
  public List<HeightWidthMaster> getAllListHeightMaster() {
    return heightWidthDao.findAll();
  }

  @Override
  public List<HeightWidthMaster> getAllActiveHeights(String openingType) {
    return heightWidthDao.findAllByOpeningType(openingType);
  }


  @Override
  public Boolean deleteById(String heightId) {
    try {
      heightWidthDao.deleteById(heightId);
      return true;
    }catch (Exception e)
    {
      e.printStackTrace();
      return false;
    }
  }
}
