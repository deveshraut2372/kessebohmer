package com.zplus.kessebohmer.service;


import com.zplus.kessebohmer.dto.req.NarrowMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.NarrowMaster;

import java.util.List;

public interface NarrowMasterService {


  Message saveNarrowMaster(NarrowMasterReq narrowMasterReq);

  Message updateNarrowMaster(NarrowMasterReq narrowMasterReq);

  List<NarrowMaster> getAllListNarrowMaster();

  NarrowMaster getByNarrowId(String narrowId);

  Boolean deleteById(String narrowId);

  List<NarrowMaster> getAllActiveNarrow();
}
