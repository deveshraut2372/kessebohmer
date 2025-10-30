package com.zplus.kessebohmer.service.impl;

import com.zplus.kessebohmer.dao.FreeSwingChartDao;
import com.zplus.kessebohmer.dto.req.FreeSlideChartReq;
import com.zplus.kessebohmer.dto.req.FreeSwingChartReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FreeSlideChartMaster;
import com.zplus.kessebohmer.model.FreeSwingChartMaster;
import com.zplus.kessebohmer.service.FreeForteChartService;
import com.zplus.kessebohmer.service.FreeSwingChartService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class FreeSwingChartServiceImpl implements FreeSwingChartService {

  @Autowired
  FreeSwingChartDao freeSwingChartDao;


  @Override
  public Message saveFreeSwingChart(FreeSwingChartReq freeSwingChartReq) {
    Message message = new Message();
    FreeSwingChartMaster freeSwingChartMaster=new FreeSwingChartMaster();
    BeanUtils.copyProperties(freeSwingChartReq,freeSwingChartMaster);
    freeSwingChartMaster.setStatus("Active");
    freeSwingChartMaster.setDate(new Date().toString());

    try {
      freeSwingChartDao.save(freeSwingChartMaster);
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
  public Message updateFreeSwingChart(FreeSwingChartReq freeSwingChartReq) {
    Message message = new Message();
    FreeSwingChartMaster freeSwingChartMaster=new FreeSwingChartMaster();
    freeSwingChartMaster=freeSwingChartDao.findById(freeSwingChartReq.getFreeSwingId()).get();
    BeanUtils.copyProperties(freeSwingChartReq,freeSwingChartMaster);
    freeSwingChartMaster.setFreeSwingId(freeSwingChartReq.getFreeSwingId());
    freeSwingChartMaster.setHeightMin(freeSwingChartReq.getHeightMin());
    freeSwingChartMaster.setHeight(freeSwingChartReq.getHeight());
    freeSwingChartMaster.setStatus(freeSwingChartReq.getStatus());
    freeSwingChartMaster.setFreeSwingSubList(freeSwingChartReq.getFreeSwingSubList());
    freeSwingChartMaster.setDate(new Date().toString());

    try {
      freeSwingChartDao.save(freeSwingChartMaster);
      message.setMessage("Record Update successfully ");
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
  public List<FreeSwingChartMaster> getAllListFreeSwingChart() {
    return freeSwingChartDao.findAll();
  }

  @Override
  public FreeSwingChartMaster getByFreeSwingChart(String freeSwingId) {
    return freeSwingChartDao.findById(freeSwingId).get();
  }

  @Override
  public List<FreeSwingChartMaster> getAllActiveFreeSwingChart() {
    return freeSwingChartDao.findAllByStatus("Active");
  }

  @Override
  public Boolean deleteById(String freeSwingId) {
    try {
      freeSwingChartDao.deleteById(freeSwingId);
      return true;
    }catch (Exception e)
    {
      e.printStackTrace();
      return false;
    }
  }






}
