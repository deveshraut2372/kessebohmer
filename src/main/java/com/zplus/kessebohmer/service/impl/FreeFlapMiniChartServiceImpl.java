package com.zplus.kessebohmer.service.impl;

import com.zplus.kessebohmer.dao.FreeFlapMiniChartDao;
import com.zplus.kessebohmer.dto.req.FreeFlapMiniChartReq;
import com.zplus.kessebohmer.dto.req.FrontTypeReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FreeFlapMiniChartMaster;
import com.zplus.kessebohmer.model.FrontTypeMaster;
import com.zplus.kessebohmer.service.FreeFlapMiniChartService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class FreeFlapMiniChartServiceImpl implements FreeFlapMiniChartService {


  @Autowired
  private FreeFlapMiniChartDao freeFlapMiniChartDao;


  @Override
  public Message saveFreeFlapMiniChart(FreeFlapMiniChartReq freeFlapMiniChartReq) {
    Message message = new Message();

    FreeFlapMiniChartMaster freeFlapMiniChartMaster=new FreeFlapMiniChartMaster();
    BeanUtils.copyProperties(freeFlapMiniChartReq,freeFlapMiniChartMaster);
    freeFlapMiniChartMaster.setStatus("Active");
    freeFlapMiniChartMaster.setDate(new Date().toString());

    try {
      freeFlapMiniChartDao.save(freeFlapMiniChartMaster);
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
  public Message updateFreeFlapMiniChart(FreeFlapMiniChartReq freeFlapMiniChartReq) {
    Message message = new Message();
    System.out.println("  freeFlapMiniChartReq ="+freeFlapMiniChartReq.toString());
    FreeFlapMiniChartMaster freeFlapMiniChartMaster=new FreeFlapMiniChartMaster();
    freeFlapMiniChartMaster=freeFlapMiniChartDao.findById(freeFlapMiniChartReq.getFreeFlapMiniId()).get();
    BeanUtils.copyProperties(freeFlapMiniChartReq,freeFlapMiniChartMaster);
    freeFlapMiniChartMaster.setFreeFlapMiniId(freeFlapMiniChartReq.getFreeFlapMiniId());
    freeFlapMiniChartMaster.setHeightMin(freeFlapMiniChartReq.getHeightMin());
    freeFlapMiniChartMaster.setHeight(freeFlapMiniChartReq.getHeight());
    freeFlapMiniChartMaster.setFreeFlapMiniSubList(freeFlapMiniChartReq.getFreeFlapMiniSubList());
    freeFlapMiniChartMaster.setStatus(freeFlapMiniChartReq.getStatus());
    freeFlapMiniChartMaster.setDate(new Date().toString());

    try {
      freeFlapMiniChartDao.save(freeFlapMiniChartMaster);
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
  public List<FreeFlapMiniChartMaster> getAllListFreeFlapMiniChart() {
    return freeFlapMiniChartDao.findAll();
  }

  @Override
  public List<FreeFlapMiniChartMaster> getAllActiveFreeFlapMiniChart() {
    return freeFlapMiniChartDao.findAllByStatus("Active");
  }

  @Override
  public Boolean deleteById(String freeFlapMiniId) {

    try {
      freeFlapMiniChartDao.deleteById(freeFlapMiniId);
      return true;
    }catch (Exception e)
    {
      e.printStackTrace();
      return false;
    }
  }

  @Override
  public FreeFlapMiniChartMaster getByFreeFlapMiniChart(String freeFlapMiniId) {

    FreeFlapMiniChartMaster freeFlapMiniChartMaster=new FreeFlapMiniChartMaster();
    freeFlapMiniChartMaster=freeFlapMiniChartDao.findById(freeFlapMiniId).get();

    return freeFlapMiniChartMaster;
  }

}
