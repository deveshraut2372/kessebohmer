package com.zplus.kessebohmer.service.impl;//package com.zplus.service.impl;
//
//import com.zplus.dao.ProjectStatisticsDao;
//import com.zplus.dto.req.ProjectStatisticsReqDto;
//import com.zplus.kessebohmer.model.ProjectStatisticsMaster;
//import com.zplus.service.ProjectStatisticsService;
//
//import org.springframework.beans.BeanUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.Date;
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class ProjectStatisticsServiceImpl implements ProjectStatisticsService {
//
//    @Autowired
//    ProjectStatisticsDao projectStatisticsDao;
//
//    @Override
//    public Boolean createProjectStatistics(ProjectStatisticsReqDto projectStatisticsReqDto) {
//
//        ProjectStatisticsMaster projectStatisticsMaster=new ProjectStatisticsMaster();
//
//        BeanUtils.copyProperties(projectStatisticsReqDto,projectStatisticsMaster);
//        projectStatisticsMaster.setStatus("Active");
//        projectStatisticsMaster.setDate(new Date());
//
//        try
//        {
//            projectStatisticsDao.deleteAll();
//            projectStatisticsDao.save(projectStatisticsMaster);
//            return true;
//        }catch (Exception e)
//        {
//            e.printStackTrace();
//            return false;
//        }
//
//    }
//
//    @Override
//    public Boolean updateProjectStatistics(ProjectStatisticsReqDto projectStatisticsReqDto) {
//
//        ProjectStatisticsMaster projectStatisticsMaster=new ProjectStatisticsMaster();
//
//        BeanUtils.copyProperties(projectStatisticsReqDto,projectStatisticsMaster);
//        projectStatisticsMaster.setProjectStatisticsId(projectStatisticsReqDto.getProjectStatisticsId());
//
//        projectStatisticsMaster.setDate(new Date());
//
//        try
//        {
//            projectStatisticsDao.save(projectStatisticsMaster);
//            return true;
//        }catch (Exception e)
//        {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public List<ProjectStatisticsMaster> getAllProjectStatistics() {
//
//        List<ProjectStatisticsMaster> list=projectStatisticsDao.findAll();
//        return list;
//    }
//
//    @Override
//    public ProjectStatisticsMaster getByProjectStatisticsId(Integer projectStatisticsId) {
//
//
//        ProjectStatisticsMaster projectStatisticsMaster=new ProjectStatisticsMaster();
//
//        try {
//            Optional<ProjectStatisticsMaster> projectStatisticsMaster1 = projectStatisticsDao.findById(projectStatisticsId);
//            projectStatisticsMaster1.ifPresent(settingMaster -> BeanUtils.copyProperties(settingMaster, projectStatisticsMaster));
//            return projectStatisticsMaster;
//        }
//        catch (Exception e)
//        {
//            e.printStackTrace();
//            return projectStatisticsMaster;
//        }
//
//    }
//
//    @Override
//    public ProjectStatisticsMaster getActiveProjectStatistics() {
//
//        ProjectStatisticsMaster projectStatisticsMasterList=projectStatisticsDao.getByStatus();
//        return projectStatisticsMasterList;
//    }
//}
