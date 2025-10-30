package com.zplus.kessebohmer.service.impl;

import com.zplus.kessebohmer.dao.ChartMasterDao;
import com.zplus.kessebohmer.dao.ContactUsDao;
import com.zplus.kessebohmer.dto.req.ChartMasterReq;
import com.zplus.kessebohmer.model.FreeFoldChartMaster;
import com.zplus.kessebohmer.service.ChartMasterService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class ChartMasterServiceImpl implements ChartMasterService {

  @Autowired
  private ChartMasterDao chartMasterDao;
  @Autowired
  private ContactUsDao contactUsDao;


  @Override
  public Boolean createChartMaster(ChartMasterReq chartMasterReq) {

    FreeFoldChartMaster freeFoldChartMaster =new FreeFoldChartMaster();
    BeanUtils.copyProperties(chartMasterReq, freeFoldChartMaster);
    freeFoldChartMaster.setStatus("Active");
    freeFoldChartMaster.setDate(new Date().toString());

    try {
      chartMasterDao.save(freeFoldChartMaster);
      return true;
    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }
  }

  @Override
  public Boolean updateChartMaster(ChartMasterReq chartMasterReq) {

    FreeFoldChartMaster freeFoldChartMaster =new FreeFoldChartMaster();
    BeanUtils.copyProperties(chartMasterReq, freeFoldChartMaster);
    freeFoldChartMaster.setFreeFoldChartId(chartMasterReq.getChartId());
    freeFoldChartMaster.setDate(new Date().toString());

    try {
      chartMasterDao.save(freeFoldChartMaster);
      return true;
    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }
  }

  @Override
  public List getAllChartMaster() {
    return chartMasterDao.findAll();
  }

  @Override
  public FreeFoldChartMaster editChartMaster(String chartId) {
    return chartMasterDao.findById(chartId).get();
  }

  @Override
  public List getActiveChartMaster() {
    return chartMasterDao.findAllByStatus("Active");
  }

  @Override
  public Boolean deleteChartMasterDetails(String chartId) {
    Boolean flag = false;
    try {
      chartMasterDao.deleteById(chartId);
      flag = true;
    } catch (Exception e) {
      e.printStackTrace();
      flag = false;
    }
    return flag;


  }





}
