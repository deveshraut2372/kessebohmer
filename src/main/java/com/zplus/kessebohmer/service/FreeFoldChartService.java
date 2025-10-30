package com.zplus.kessebohmer.service;

import com.zplus.kessebohmer.dto.req.FreeFoldChartReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FreeFoldChartMaster;

import java.util.List;

public interface FreeFoldChartService {
  Message saveFreeFoldChart(FreeFoldChartReq freeFoldChartReq);

  Message updateFreeFoldChart(FreeFoldChartReq freeFoldChartReq);

  List<FreeFoldChartMaster> getAllListFreeFoldChart();

  FreeFoldChartMaster getByFreeFoldChart(String freeFoldChartId);

  List<FreeFoldChartMaster> getAllActiveFreeFoldChart();

  Boolean deleteById(String freeFoldChartId);
}
