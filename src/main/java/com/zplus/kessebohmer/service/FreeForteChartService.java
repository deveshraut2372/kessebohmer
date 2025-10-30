package com.zplus.kessebohmer.service;

import com.zplus.kessebohmer.dto.req.FreeForteChartReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FreeForteChartMaster;

import java.util.List;

public interface FreeForteChartService {
  Message saveFreeForteChart(FreeForteChartReq freeForteChartReq);

  Message updateFreeForteChart(FreeForteChartReq freeForteChartReq);

  List<FreeForteChartMaster> getAllListFreeForteChart();

  FreeForteChartMaster getByFreeForteChart(String freeForteId);

  List<FreeForteChartMaster> getAllActiveFreeForteChart();

  Boolean deleteById(String freeForteId);
}
