package com.zplus.kessebohmer.service;




import com.zplus.kessebohmer.dto.req.AboutUsMasterReqDto;
import com.zplus.kessebohmer.model.AboutUsMaster;

import java.util.List;

public interface AboutUsMasterService {
    Boolean create(AboutUsMasterReqDto aboutUsMasterReqDto);

    Boolean update(AboutUsMasterReqDto aboutUsMasterReqDto);

    AboutUsMaster getByAboutUsId(String aboutUsId);

    List getAllAboutUs();

    List activeAboutUs();

    Boolean deleteById(String aboutUsId);
}



