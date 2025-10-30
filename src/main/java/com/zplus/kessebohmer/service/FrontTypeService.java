package com.zplus.kessebohmer.service;

import com.zplus.kessebohmer.dto.req.FooterMasterReqDto;
import com.zplus.kessebohmer.dto.req.FrontTypeReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FrontTypeMaster;

import java.util.List;

public interface FrontTypeService {
  Boolean deleteById(String frontTypeId);

  List<FrontTypeMaster> getAllActiveFrontType();

  FrontTypeMaster getByFrontType(String frontTypeId);

  List<FrontTypeMaster> getAllListfrontType();

  Message updateFrontType(FrontTypeReq frontTypeReq);

  Message saveFrontType(FrontTypeReq frontTypeReq);

  List<FrontTypeMaster> getAllByOpenType(String openType);
}
