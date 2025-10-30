package com.zplus.kessebohmer.service;

import com.zplus.kessebohmer.dto.req.ResultMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.ResultMaster;

import java.util.List;

public interface ResultMasterService {
  Message saveResultMaster(ResultMasterReq resultMasterReq);

  Message updateResultMaster(ResultMasterReq resultMasterReq);

  List<ResultMaster> getAllListResultMaster();

  ResultMaster getByResultId(String resultId);

  List<ResultMaster> getAllActiveResults();

  Boolean deleteById(String resultId);

  ResultMaster getResult(String openingType, String frontType);
}
