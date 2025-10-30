package com.zplus.kessebohmer.service;


import com.zplus.kessebohmer.dto.req.BannerMasterReqDto;
import com.zplus.kessebohmer.model.BannerMaster;

import java.util.List;

public interface BannerMasterService {

    List<BannerMaster> getAllListBannerMaster();

    BannerMaster getByBannerId(String bannerId);

    List getActiveListBannerMaster();

    Boolean createBannerData(BannerMasterReqDto bannerMasterReqDto);

    Boolean updateBannerData(BannerMasterReqDto bannerMasterReqDto);

    Boolean deleteById(String bannerId);
}
