package com.zplus.kessebohmer.service;

import com.zplus.kessebohmer.dto.req.FreeSlideChartReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FreeSlideChartMaster;

import java.util.List;

public interface FreeSlideChartService {
  Message saveFreeSlideChart(FreeSlideChartReq freeSlideChartReq);

  Message updateFreeSlideChart(FreeSlideChartReq freeSlideChartReq);

  List<FreeSlideChartMaster> getAllListFreeSlideChart();

  FreeSlideChartMaster getByFreeSlideChart(String freeSlideId);

  List<FreeSlideChartMaster> getAllActiveFreeSlideChart();

  Boolean deleteById(String freeSlideId);
}
