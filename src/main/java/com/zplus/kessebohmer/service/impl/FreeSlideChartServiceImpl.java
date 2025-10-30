package com.zplus.kessebohmer.service.impl;

import com.zplus.kessebohmer.dao.FreeSlideChartDao;
import com.zplus.kessebohmer.dto.req.FreeForteChartReq;
import com.zplus.kessebohmer.dto.req.FreeSlideChartReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FreeForteChartMaster;
import com.zplus.kessebohmer.model.FreeSlideChartMaster;
import com.zplus.kessebohmer.service.FreeSlideChartService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class FreeSlideChartServiceImpl implements FreeSlideChartService {

  @Autowired
  FreeSlideChartDao freeSlideChartDao;


  @Override
  public Message saveFreeSlideChart(FreeSlideChartReq freeSlideChartReq) {
    Message message = new Message();

    FreeSlideChartMaster freeSlideChartMaster=new FreeSlideChartMaster();
    BeanUtils.copyProperties(freeSlideChartReq,freeSlideChartMaster);
    freeSlideChartMaster.setStatus("Active");
    freeSlideChartMaster.setDate(new Date().toString());

    try {
      freeSlideChartDao.save(freeSlideChartMaster);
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
  public Message updateFreeSlideChart(FreeSlideChartReq freeSlideChartReq) {
    Message message = new Message();

    FreeSlideChartMaster freeSlideChartMaster=new FreeSlideChartMaster();
    BeanUtils.copyProperties(freeSlideChartReq,freeSlideChartMaster);
    freeSlideChartMaster.setFreeSlideId(freeSlideChartReq.getFreeSlideId());
    freeSlideChartMaster.setStatus("Active");
    freeSlideChartMaster.setDate(new Date().toString());

    try {
      freeSlideChartDao.save(freeSlideChartMaster);
      message.setMessage("Record  Update successfully ");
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
  public List<FreeSlideChartMaster> getAllListFreeSlideChart() {
    return freeSlideChartDao.findAll();
  }

  @Override
  public FreeSlideChartMaster getByFreeSlideChart(String freeSlideId) {
    return freeSlideChartDao.findById(freeSlideId).get();
  }

  @Override
  public List<FreeSlideChartMaster> getAllActiveFreeSlideChart() {
    return freeSlideChartDao.findAllByStatus("Active");
  }

  @Override
  public Boolean deleteById(String freeSlideId) {
    try {
      freeSlideChartDao.deleteById(freeSlideId);
      return true;
    }catch (Exception e)
    {
      e.printStackTrace();
      return false;
    }

  }
}
