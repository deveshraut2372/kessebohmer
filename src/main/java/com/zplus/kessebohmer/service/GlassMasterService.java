package com.zplus.kessebohmer.service;

import com.zplus.kessebohmer.dto.req.GlassMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.GlassMaster;

import java.util.List;

public interface GlassMasterService {
  Message saveGlassMaster(GlassMasterReq glassMasterReq);

  Message updateGlassMaster(GlassMasterReq glassMasterReq);

  List<GlassMaster> getAllListGlassMaster();

  GlassMaster getByGlassId(String glassId);

  List<GlassMaster> getAllActiveGlasses(String frontType);

  Boolean deleteById(String glassId);
}
