package com.zplus.kessebohmer.service;

import com.zplus.kessebohmer.dto.req.ChartMasterReq;
import com.zplus.kessebohmer.model.FreeFoldChartMaster;

import java.util.List;

public interface ChartMasterService {
  Boolean createChartMaster(ChartMasterReq chartMasterReq);

  Boolean updateChartMaster(ChartMasterReq chartMasterReq);

  List getAllChartMaster();

  FreeFoldChartMaster editChartMaster(String chartId);

  List getActiveChartMaster();

  Boolean deleteChartMasterDetails(String chartId);
}
