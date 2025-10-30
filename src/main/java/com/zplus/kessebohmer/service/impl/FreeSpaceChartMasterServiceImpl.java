package com.zplus.kessebohmer.service.impl;

import com.zplus.kessebohmer.dao.FreeSpaceChartMasterDao;
import com.zplus.kessebohmer.dto.req.FooterMasterReqDto;
import com.zplus.kessebohmer.dto.req.FreeSpaceChartMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FooterMaster;
import com.zplus.kessebohmer.model.FreeSpaceChartMaster;
import com.zplus.kessebohmer.service.FreeSpaceChartMasterService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class FreeSpaceChartMasterServiceImpl implements FreeSpaceChartMasterService {

  @Autowired
  private FreeSpaceChartMasterDao freeSpaceChartMasterDao;

  @Override
  public Message saveFreeSpaceChartMaster(FreeSpaceChartMasterReq freeSpaceChartMasterReq) {
    Message message = new Message();

    FreeSpaceChartMaster freeSpaceChartMaster=new FreeSpaceChartMaster();

    BeanUtils.copyProperties(freeSpaceChartMasterReq,freeSpaceChartMaster);
    freeSpaceChartMaster.setStatus("Active");
    freeSpaceChartMaster.setDate(new Date().toString());

    try {
      freeSpaceChartMasterDao.save(freeSpaceChartMaster);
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
  public Message updateFreeSpaceChartMaster(FreeSpaceChartMasterReq freeSpaceChartMasterReq) {
    Message message = new Message();

    FreeSpaceChartMaster freeSpaceChartMaster=new FreeSpaceChartMaster();

    BeanUtils.copyProperties(freeSpaceChartMasterReq,freeSpaceChartMaster);
    freeSpaceChartMaster.setFreeSpaceChartId(freeSpaceChartMasterReq.getFreeSpaceChartId());
    freeSpaceChartMaster.setHeight(freeSpaceChartMasterReq.getHeight());
    freeSpaceChartMaster.setFreeSpaceWeightReqList(freeSpaceChartMasterReq.getFreeSpaceWeightReqList());
    freeSpaceChartMaster.setStatus("Active");
    freeSpaceChartMaster.setDate(new Date().toString());

    try {
      freeSpaceChartMasterDao.save(freeSpaceChartMaster);
      message.setMessage("Record  Update successfully ");
      message.setFlag(true);
      return message;

    } catch (Exception e) {
      e.printStackTrace();
      message.setMessage("Record Does Not Update ");
      message.setFlag(false);
      return message;
    }
  }

  @Override
  public List<FreeSpaceChartMaster> getAllListFreeSpaceChartMaster() {
    return freeSpaceChartMasterDao.findAll();
  }

  @Override
  public FreeSpaceChartMaster getByFreeSpaceChartId(String freeSpaceChartId) {
    System.out.println(" freeSpaceChartId = "+freeSpaceChartId);
    FreeSpaceChartMaster freeSpaceChartMaster=new FreeSpaceChartMaster();
    freeSpaceChartMaster=freeSpaceChartMasterDao.findById(freeSpaceChartId).get();
    return freeSpaceChartMaster;
  }

  @Override
  public List<FreeSpaceChartMaster> getAllActiveFreeSlideChart() {
    return freeSpaceChartMasterDao.findByStatus("Active");
  }

  @Override
  public Boolean deleteById(String freeSpaceChartId) {
    try {
      freeSpaceChartMasterDao.deleteById(freeSpaceChartId);
      return true;
    }catch (Exception e)
    {
      e.printStackTrace();
      return false;
    }
  }





}
