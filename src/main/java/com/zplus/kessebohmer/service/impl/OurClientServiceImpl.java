package com.zplus.kessebohmer.service.impl;//package com.zplus.service.impl;
//
//
//import com.zplus.dao.OurClientDao;
//import com.zplus.dto.req.OurClientReqDto;
//import com.zplus.kessebohmer.model.OurClientMaster;
//import com.zplus.service.OurClientService;
//import org.springframework.beans.BeanUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class OurClientServiceImpl implements OurClientService {
//
//    @Autowired
//    private OurClientDao ourClientDao;
//
//    @Override
//    public Boolean saveOurClientMaster(OurClientReqDto ourClientReqDto) {
//        OurClientMaster ourClientMaster = new OurClientMaster();
//        BeanUtils.copyProperties(ourClientReqDto, ourClientMaster);
//        try {
//            ourClientDao.save(ourClientMaster);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public Boolean updateOurClientMaster(OurClientReqDto ourClientReqDto) {
//        OurClientMaster ourClientMaster = new OurClientMaster();
//        ourClientMaster.setOurClientId(ourClientReqDto.getOurClientId());
//        BeanUtils.copyProperties(ourClientReqDto, ourClientMaster);
//        try {
//            ourClientDao.save(ourClientMaster);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public List<OurClientMaster> getAllListOurClientMaster() {
//        return ourClientDao.findAll();
//    }
//
//    @Override
//    public OurClientMaster getByOurClientId(Integer ourClientId) {
//        OurClientMaster ourClientMaster = new OurClientMaster();
//        try {
//            Optional<OurClientMaster> ourClientMaster1 = ourClientDao.findById(ourClientId);
//            ourClientMaster1.ifPresent(settingMaster -> BeanUtils.copyProperties(settingMaster, ourClientMaster));
//            return ourClientMaster;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ourClientMaster;
//        }
//    }
//
//    @Override
//    public List getActiveListOurClientMaster() {
//        List<OurClientMaster> list = ourClientDao.findByStatus("Active");
//        return list;
//    }
//}
//
