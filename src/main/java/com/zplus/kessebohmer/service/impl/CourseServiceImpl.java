package com.zplus.kessebohmer.service.impl;//package com.zplus.service.impl;
//
//import com.zplus.dao.CourseMasterDao;
//import com.zplus.kessebohmer.model.CourseMaster;
//import com.zplus.service.CourseMasterService;
//import org.springframework.beans.BeanUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class CourseServiceImpl implements CourseMasterService {
//    @Autowired
//    private CourseMasterDao courseMasterDao;
//
//    @Override
//    public Boolean createCourseMaster(CourseMaster courseMaster) {
//        CourseMaster courseMaster1 = new CourseMaster();
//
//        BeanUtils.copyProperties(courseMaster, courseMaster1);
//
//        try {
//            courseMasterDao.save(courseMaster1);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public Boolean updateCourseData(CourseMaster courseMaster) {
//        CourseMaster courseMaster1 = new CourseMaster();
//
//        courseMaster1.setCourseId(courseMaster.getCourseId());
//        BeanUtils.copyProperties(courseMaster, courseMaster1);
//
//        try {
//            courseMasterDao.save(courseMaster1);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public List getAllCourseMaster() {
//        return courseMasterDao.findAll();
//    }
//
//    @Override
//    public CourseMaster editCourseMaster(Integer courseId) {
//        CourseMaster courseMaster = new CourseMaster();
//        try {
//            Optional<CourseMaster> courseMasterOptional = courseMasterDao.findById(courseId);
//            courseMasterOptional.ifPresent(settingMaster -> BeanUtils.copyProperties(settingMaster, courseMaster));
//            return courseMaster;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return courseMaster;
//        }
//    }
//
//    @Override
//    public Boolean deleteCourseMaster(Integer courseId) {
//        try {
//            courseMasterDao.deleteCourseMaster(courseId);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public Boolean deleteById(Integer courseId) {
//        Boolean flag=false;
//        try {
//            courseMasterDao.deleteById(courseId);
//            flag=true;
//        }catch (Exception e)
//        {
//            e.printStackTrace();
//            flag=false;
//        }
//        return flag;
//    }
//
//}
//
//
//
//
//
