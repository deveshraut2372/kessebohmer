package com.zplus.kessebohmer.service;

import com.zplus.kessebohmer.dto.req.OpeningTypeReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.OpeningTypeMaster;

import java.util.List;

public interface OpeningTypeService {


  Message saveOpeningType(OpeningTypeReq openingTypeReq);

  Message updateOpeningType(OpeningTypeReq openingTypeReq);

  List<OpeningTypeMaster> getAllListOpeningTypeMaster();

  OpeningTypeMaster getByOpeningTypeByOpeningTypeId(String openingTypeId);

  List<OpeningTypeMaster> getAllActiveOpenTypes();

  Boolean deleteById(String openingTypeId);
}
