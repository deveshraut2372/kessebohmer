package com.zplus.kessebohmer.service.impl;

import com.zplus.kessebohmer.dao.FreeFoldChartDao;
import com.zplus.kessebohmer.dto.req.FreeFoldChartReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FreeFoldChartMaster;
import com.zplus.kessebohmer.service.FreeFoldChartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FreeFoldChartServiceImpl implements FreeFoldChartService {

  @Autowired
  private FreeFoldChartDao freeFoldChartDao;


  @Override
  public Message saveFreeFoldChart(FreeFoldChartReq freeFoldChartReq) {
    return null;
  }

  @Override
  public Message updateFreeFoldChart(FreeFoldChartReq freeFoldChartReq) {
    return null;
  }

  @Override
  public List<FreeFoldChartMaster> getAllListFreeFoldChart() {
    return null;
  }

  @Override
  public FreeFoldChartMaster getByFreeFoldChart(String freeFoldChartId) {
    return null;
  }

  @Override
  public List<FreeFoldChartMaster> getAllActiveFreeFoldChart() {
    return null;
  }

  @Override
  public Boolean deleteById(String freeFoldChartId) {
    return null;
  }
}
