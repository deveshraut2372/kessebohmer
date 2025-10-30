package com.zplus.kessebohmer.service;

import com.zplus.kessebohmer.dto.req.FreeSpaceChartMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FreeSpaceChartMaster;

import java.util.List;

public interface FreeSpaceChartMasterService {
  Message saveFreeSpaceChartMaster(FreeSpaceChartMasterReq freeSpaceChartMasterReq);

  Message updateFreeSpaceChartMaster(FreeSpaceChartMasterReq freeSpaceChartMasterReq);

  List<FreeSpaceChartMaster> getAllListFreeSpaceChartMaster();

  FreeSpaceChartMaster getByFreeSpaceChartId(String freeSpaceChartId);

  List<FreeSpaceChartMaster> getAllActiveFreeSlideChart();

  Boolean deleteById(String freeSpaceChartId);
}
