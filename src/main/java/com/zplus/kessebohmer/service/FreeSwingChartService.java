package com.zplus.kessebohmer.service;

import com.zplus.kessebohmer.dto.req.FreeSwingChartReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FreeSwingChartMaster;

import java.util.List;

public interface FreeSwingChartService {


  Message saveFreeSwingChart(FreeSwingChartReq freeSwingChartReq);

  Message updateFreeSwingChart(FreeSwingChartReq freeSwingChartReq);

  List<FreeSwingChartMaster> getAllListFreeSwingChart();

  FreeSwingChartMaster getByFreeSwingChart(String freeSwingId);

  List<FreeSwingChartMaster> getAllActiveFreeSwingChart();

  Boolean deleteById(String freeSwingId);
}
