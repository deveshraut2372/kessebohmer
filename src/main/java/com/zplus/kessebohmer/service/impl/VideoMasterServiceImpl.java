package com.zplus.kessebohmer.service.impl;//package com.zplus.service.impl;
//
//
//import com.zplus.dao.VideoDao;
//import com.zplus.dto.req.VideoMasterReqDto;
//import com.zplus.kessebohmer.model.VideoMaster;
//import com.zplus.service.VideoMasterService;
//import org.springframework.beans.BeanUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class VideoMasterServiceImpl implements VideoMasterService {
//
//    @Autowired
//    private VideoDao videoDao;
//
//    @Override
//    public boolean create(VideoMasterReqDto videoMasterReqDto) {
//        VideoMaster videoMaster=new VideoMaster();
//        BeanUtils.copyProperties(videoMasterReqDto,videoMaster);
//        try {
//            videoDao.save(videoMaster);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public boolean update(VideoMasterReqDto videoMasterReqDto) {
//        VideoMaster videoMaster=new VideoMaster();
//        videoMaster.setVideoId(videoMasterReqDto.getVideoId());
//        BeanUtils.copyProperties(videoMasterReqDto,videoMaster);
//        try {
//            videoDao.save(videoMaster);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public VideoMaster getByVideoId(Integer videoId) {
//        VideoMaster videoMaster=new VideoMaster();
//        try {
//            Optional<VideoMaster> videoMaster1=videoDao.findById(videoId);
//            videoMaster1.ifPresent(settingMaster -> BeanUtils.copyProperties(settingMaster, videoMaster));
//            return videoMaster;
//        }
//        catch (Exception e) {
//            e.printStackTrace();
//            return videoMaster;
//        }
//    }
//
//    @Override
//    public List getAllVideoMaster() {
//        return videoDao.findAll();
//    }
//
//    @Override
//    public List activeVideoMaster() {
//        return  videoDao.findAllByVideoStatus("Active");
//
//    }
//
//    @Override
//    public Boolean deleteVideoMaster(Integer videoId) {
//        try {
//            videoDao.deleteByAudioId(videoId);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//}
