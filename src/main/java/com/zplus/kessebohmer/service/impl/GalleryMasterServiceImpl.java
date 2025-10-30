package com.zplus.kessebohmer.service.impl;//package com.zplus.service.impl;
//
//import com.zplus.dao.GalleryMasterDao;
//import com.zplus.dto.req.GalleryMasterReqDto;
//import com.zplus.dto.res.Message;
//import com.zplus.kessebohmer.model.GalleryMaster;
//import com.zplus.service.GalleryMasterService;
//
//import org.springframework.beans.BeanUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.Date;
//import java.util.List;
//
//@Service
//public class GalleryMasterServiceImpl implements GalleryMasterService {
//
//
//    @Autowired
//    private GalleryMasterDao galleryMasterDao;
//    @Override
//    public Message saveGalleryMaster(GalleryMasterReqDto galleryMasterReqDto) {
//
//        Message message=new Message();
//
//        GalleryMaster galleryMaster=new GalleryMaster();
//        BeanUtils.copyProperties(galleryMasterReqDto,galleryMaster);
//        galleryMaster.setStatus("Active");
//        galleryMaster.setDate(new Date());
//        try
//        {
//            galleryMasterDao.save(galleryMaster);
//            message.setFlag(true);
//            message.setMessage(" image is saved ");
//            return message;
//        }catch (Exception e)
//        {
//            e.printStackTrace();
//            message.setFlag(false);
//            message.setMessage(" image is does not saved ");
//            return message;
//        }
//
//    }
//
//    @Override
//    public Message updatePortfolioData(GalleryMasterReqDto galleryMasterReqDto) {
//        Message message=new Message();
//
//        GalleryMaster galleryMaster=new GalleryMaster();
//        BeanUtils.copyProperties(galleryMasterReqDto,galleryMaster);
//        galleryMaster.setGalleryId(galleryMasterReqDto.getGalleryId());
//        galleryMaster.setDate(new Date());
//        try
//        {
//            galleryMasterDao.save(galleryMaster);
//            message.setFlag(true);
//            message.setMessage(" image is Updated ");
//            return message;
//        }catch (Exception e)
//        {
//            e.printStackTrace();
//            message.setFlag(false);
//            message.setMessage(" image is does not Updated ");
//            return message;
//        }
//    }
//
//    @Override
//    public List<GalleryMaster> getAllListGalleryMaster() {
//        List list =galleryMasterDao.findAll();
//        return list;
//    }
//
//    @Override
//    public List<GalleryMaster> getAllActiveGalleryMaster() {
//        return galleryMasterDao.findAllByStatus("Active");
//    }
//
//    @Override
//    public GalleryMaster getBygalleryId(Integer galleryId) {
//        GalleryMaster galleryMaster=galleryMasterDao.findById(galleryId).get();
//        return galleryMaster;
//    }
//}
