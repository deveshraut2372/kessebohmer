package com.zplus.kessebohmer.service;

import com.zplus.kessebohmer.dto.req.FreeFlapMiniChartReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FreeFlapMiniChartMaster;

import java.util.List;

public interface FreeFlapMiniChartService {


  Message saveFreeFlapMiniChart(FreeFlapMiniChartReq freeFlapMiniChartReq);

  Message updateFreeFlapMiniChart(FreeFlapMiniChartReq freeFlapMiniChartReq);

  List<FreeFlapMiniChartMaster> getAllListFreeFlapMiniChart();

  List<FreeFlapMiniChartMaster> getAllActiveFreeFlapMiniChart();

  Boolean deleteById(String freeFlapMiniId);

  FreeFlapMiniChartMaster getByFreeFlapMiniChart(String freeFlapMiniId);
}
