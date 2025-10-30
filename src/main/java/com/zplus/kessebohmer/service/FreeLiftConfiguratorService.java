package com.zplus.kessebohmer.service;

import com.zplus.kessebohmer.Exception.FreeLiftException;
import com.zplus.kessebohmer.dto.HeightCheckReq;
import com.zplus.kessebohmer.dto.req.FreeLiftConfiguratorReq;
import com.zplus.kessebohmer.dto.req.FreeLiftConfiguratorResultRes;
import com.zplus.kessebohmer.dto.req.WidthCheckReq;
import com.zplus.kessebohmer.dto.res.FreeLiftConfiguratorRes;
import com.zplus.kessebohmer.dto.res.Message;

import java.util.List;

public interface FreeLiftConfiguratorService {
  Double findFreeLiftConfigurator(FreeLiftConfiguratorReq freeLiftConfiguratorReq);
  FreeLiftConfiguratorRes   findFreeLiftConfigurators(FreeLiftConfiguratorReq freeLiftConfiguratorReq) throws FreeLiftException;
  List<FreeLiftConfiguratorResultRes> getFree_Lift_Coonfigurator(FreeLiftConfiguratorRes freeLiftConfiguratorRes);

  Message checkHeight(HeightCheckReq heightCheckReq);

  Message checkWidth(WidthCheckReq widthCheckReq);
}
