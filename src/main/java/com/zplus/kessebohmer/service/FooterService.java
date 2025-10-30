package com.zplus.kessebohmer.service;


import com.zplus.kessebohmer.dto.req.FooterMasterReqDto;
import com.zplus.kessebohmer.dto.res.Message;

import java.util.List;

public interface FooterService {
    Message saveFooterMaster(FooterMasterReqDto footerMasterReqDto);

    Message updateFooterMaster(FooterMasterReqDto footerMasterReqDto);

    List<com.zplus.kessebohmer.model.FooterMaster> getAllListFooterMaster();

    com.zplus.kessebohmer.model.FooterMaster getByFooterId(String footerId);

    com.zplus.kessebohmer.model.FooterMaster getAllActiveFooters();

    Boolean deleteById(String footerId);
}
