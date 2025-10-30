package com.zplus.kessebohmer.service.impl;

import com.zplus.kessebohmer.dao.FreeForteChartDao;
import com.zplus.kessebohmer.dto.req.FreeForteChartReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FreeFlapMiniChartMaster;
import com.zplus.kessebohmer.model.FreeFoldChartMaster;
import com.zplus.kessebohmer.model.FreeForteChartMaster;
import com.zplus.kessebohmer.service.FreeForteChartService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class FreeForteChartServiceImpl implements FreeForteChartService {


  @Autowired
  private FreeForteChartDao freeForteChartDao;


  @Override
  public Message saveFreeForteChart(FreeForteChartReq freeForteChartReq) {
    Message message = new Message();

    FreeForteChartMaster freeForteChartMaster=new FreeForteChartMaster();
    BeanUtils.copyProperties(freeForteChartReq,freeForteChartMaster);
    freeForteChartMaster.setStatus("Active");
    freeForteChartMaster.setDate(new Date().toString());

    try {
      freeForteChartDao.save(freeForteChartMaster);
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
  public Message updateFreeForteChart(FreeForteChartReq freeForteChartReq) {
    Message message = new Message();

    FreeForteChartMaster freeForteChartMaster=new FreeForteChartMaster();
    BeanUtils.copyProperties(freeForteChartReq,freeForteChartMaster);
    freeForteChartMaster.setFreeForteId(freeForteChartReq.getFreeForteId());
    freeForteChartMaster.setDate(new Date().toString());

    try {
      freeForteChartDao.save(freeForteChartMaster);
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
  public List<FreeForteChartMaster> getAllListFreeForteChart() {
    return freeForteChartDao.findAll();
  }

  @Override
  public FreeForteChartMaster getByFreeForteChart(String freeForteId) {
    return freeForteChartDao.findById(freeForteId).get();
  }

  @Override
  public List<FreeForteChartMaster> getAllActiveFreeForteChart() {
    return freeForteChartDao.findAllByStatus("Active");
  }

  @Override
  public Boolean deleteById(String freeForteId) {
    try {
      freeForteChartDao.deleteById(freeForteId);
      return true;
    }catch (Exception e)
    {
      e.printStackTrace();
      return false;
    }
  }

}
