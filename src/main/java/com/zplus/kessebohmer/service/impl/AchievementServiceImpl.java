package com.zplus.kessebohmer.service.impl;//package com.zplus.service.impl;
//
//import com.zplus.dao.AchievementDao;
//import com.zplus.dto.req.AchievementReqDto;
//import com.zplus.kessebohmer.model.AchievementMaster;
//import com.zplus.service.AchievementService;
//import org.springframework.beans.BeanUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class AchievementServiceImpl implements AchievementService {
//    @Autowired
//    private AchievementDao achievementDao;
//
//    @Override
//    public Boolean createAchievementMaster(AchievementReqDto achievementReqDto) {
//        AchievementMaster achievementMaster=new AchievementMaster();
//        BeanUtils.copyProperties(achievementReqDto,achievementMaster);
//        try {
//            achievementDao.save(achievementMaster);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public Boolean updateAchievementMaster(AchievementReqDto achievementReqDto) {
//        AchievementMaster achievementMaster=new AchievementMaster();
//        BeanUtils.copyProperties(achievementReqDto,achievementMaster);
//        try {
//            achievementDao.save(achievementMaster);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public List getAllAchievementMaster() {
//        return achievementDao.findAll();
//
//    }
//
//    @Override
//    public List getAchievementList() {
//        return achievementDao.findAllByStatus("Active");
//    }
//
//    @Override
//    public AchievementMaster getByAchievementId(Integer achievementId) {
//        AchievementMaster achievementMaster=new AchievementMaster();
//        try {
//            Optional<AchievementMaster> achievementMaster1=achievementDao.findById(achievementId);
//            achievementMaster1.ifPresent(settingMaster -> BeanUtils.copyProperties(settingMaster, achievementMaster));
//            return achievementMaster;
//        }
//        catch (Exception e) {
//            e.printStackTrace();
//            return achievementMaster;
//        }
//    }
//
//    @Override
//    public Boolean deleteById(Integer achievementId) {
//        Boolean flag=false;
//        try {
//            achievementDao.deleteById(achievementId);
//            flag=true;
//        }catch (Exception e)
//        {
//            e.printStackTrace();
//            flag=false;
//        }
//        return flag;
//    }
//    }
//
