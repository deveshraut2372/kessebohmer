package com.zplus.kessebohmer.service.impl;//package com.zplus.service.impl;
//
//import com.zplus.dao.NewsDao;
//import com.zplus.dto.req.NewsMasterReqDto;
//import com.zplus.kessebohmer.model.NewsMaster;
//import com.zplus.service.NewsMasterService;
//import org.springframework.beans.BeanUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class NewsMasterServiceImpl implements NewsMasterService {
//
//    @Autowired
//    public NewsDao newsDao;
//
//    @Override
//    public Boolean saveNewsMaster(NewsMasterReqDto newsMasterReqDto) {
//        NewsMaster newsMaster = new NewsMaster();
//        BeanUtils.copyProperties(newsMasterReqDto, newsMaster);
//        try {
//            newsDao.save(newsMaster);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public Boolean updateNewsMaster(NewsMasterReqDto newsMasterReqDto) {
//        NewsMaster newsMaster = new NewsMaster();
//        newsMaster.setNewsId(newsMasterReqDto.getNewsId());
//        BeanUtils.copyProperties(newsMasterReqDto, newsMaster);
//        try {
//            newsDao.save(newsMaster);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public List<NewsMaster> getAllListNewsMaster() {
//        return newsDao.findAll();
//    }
//
//    @Override
//    public NewsMaster getByNewsId(Integer newsId) {
//        NewsMaster newsMaster=new NewsMaster();
//        try {
//            Optional<NewsMaster> newsMasterOptional=newsDao.findById(newsId);
//            newsMasterOptional.ifPresent(settingMaster -> BeanUtils.copyProperties(settingMaster, newsMaster));
//            return newsMaster;
//        }
//        catch (Exception e) {
//            e.printStackTrace();
//            return newsMaster;
//        }
//    }
//
//    @Override
//    public List getActiveListNewsMaster() {
//        List<NewsMaster> list=newsDao.findByStatus("Active");
//        return list;
//    }
//
//    @Override
//    public Boolean deleteNewsMasterDetails(Integer newsId) {
//        Boolean flag = false;
//        try {
//            newsDao.deleteById(newsId);
//            flag = true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            flag = false;
//        }
//        return flag;
//    }
//
//}
