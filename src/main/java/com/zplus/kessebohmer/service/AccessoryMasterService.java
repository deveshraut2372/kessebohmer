package com.zplus.kessebohmer.service;

import com.zplus.kessebohmer.dto.req.AccessoryMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.AccessoryMaster;

import java.util.List;

public interface AccessoryMasterService {
  Message saveAccessoryMaster(AccessoryMasterReq accessoryMasterReq);

  Message updateAccessoryMaster(AccessoryMasterReq accessoryMasterReq);

  List<AccessoryMaster> getAllListAccessoryMaster();

  AccessoryMaster getByAccessoryId(String accessoryId);

  List<AccessoryMaster> getAllActiveAccessoryes();

  Boolean deleteById(String accessoryId);

  Boolean addFrameFrontData();
}
