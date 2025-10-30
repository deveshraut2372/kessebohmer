package com.zplus.kessebohmer.service;

import com.zplus.kessebohmer.dto.req.HeightWidthMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.HeightWidthMaster;

import java.util.List;

public interface HeightWidthMasterService
{

  HeightWidthMaster getByHeightId(String heightId);

  Message saveHeightMaster(HeightWidthMasterReq heightWidthMasterReq);

  Message updateHeightMaster(HeightWidthMasterReq heightWidthMasterReq);

  List<HeightWidthMaster> getAllListHeightMaster();

  List<HeightWidthMaster> getAllActiveHeights(String openingType);

  Boolean deleteById(String heightId);
}
