package com.zplus.kessebohmer.service;





import com.zplus.kessebohmer.dto.req.ContactUsReqDto;

import java.util.List;

public interface ContactUsService {
    Boolean createContactUs(ContactUsReqDto contactUsReqDto);

    Boolean updateContactUsMaster(ContactUsReqDto contactUsReqDto);

    List getAllContactUsMaster();

    com.zplus.kessebohmer.model.ContactUsMaster editContactUsMaster(String contactId);

    List getActiveContactUsMaster();

    Boolean deleteContactMasterDetails(String contactId);
}
