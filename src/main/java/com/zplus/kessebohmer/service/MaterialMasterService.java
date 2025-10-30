package com.zplus.kessebohmer.service;

import com.zplus.kessebohmer.dto.req.MaterialMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.MaterialMaster;

import java.util.List;

public interface MaterialMasterService {


  Message saveMaterialMaster(MaterialMasterReq saveMaterialMaster);

  Message updateMaterialMaster(MaterialMasterReq materialMasterReq);

  List<MaterialMaster> getAllListMaterialMaster();

  MaterialMaster getByMaterialId(String materialId);

  List<MaterialMaster> getAllActiveMaterials();

  Boolean deleteById(String materialId);
}
