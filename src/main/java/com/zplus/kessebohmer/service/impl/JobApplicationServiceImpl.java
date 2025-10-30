package com.zplus.kessebohmer.service.impl;//package com.zplus.service.impl;
//
//import com.zplus.dao.JobApplicationDao;
//import com.zplus.dto.req.JobApplicationReqDto;
//import com.zplus.dto.res.JobApplicationResDto;
//import com.zplus.kessebohmer.model.JobApplicationMaster;
//import com.zplus.service.JobApplicationService;
//import org.springframework.beans.BeanUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class JobApplicationServiceImpl implements JobApplicationService {
//
//    @Autowired
//    private JobApplicationDao jobApplicationDao;
//
//    @Override
//    public Boolean createJobApplicationMaster(JobApplicationReqDto jobApplicationReqDto) {
//        JobApplicationMaster jobApplicationMaster = new JobApplicationMaster();
//
//        BeanUtils.copyProperties(jobApplicationReqDto, jobApplicationMaster);
//
//        try {
//            jobApplicationDao.save(jobApplicationMaster);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public Boolean updateJobApplicationMaster(JobApplicationReqDto jobApplicationReqDto) {
//        JobApplicationMaster jobApplicationMaster = new JobApplicationMaster();
//
//        jobApplicationMaster.setJobApplicationId(jobApplicationReqDto.getJobApplicationId());
//        BeanUtils.copyProperties(jobApplicationReqDto, jobApplicationMaster);
//
//        try {
//            jobApplicationDao.save(jobApplicationMaster);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//
//    @Override
//    public List getAllJobApplicationMaster() {
//    return jobApplicationDao.findAll();
//    }
//
//    @Override
//    public JobApplicationResDto editJobApplicationMaster(Integer jobApplicationId) {
//        JobApplicationResDto jobApplicationResDto=new JobApplicationResDto();
//        try {
//            Optional<JobApplicationResDto> jobApplicationResDto1=jobApplicationDao.getByJobApplicationId(jobApplicationId);
//            jobApplicationResDto1.ifPresent(settingMaster -> BeanUtils.copyProperties(settingMaster, jobApplicationResDto));
//            return jobApplicationResDto;
//        }
//        catch (Exception e) {
//            e.printStackTrace();
//            return jobApplicationResDto;
//        }
//    }
//
//    @Override
//    public Boolean deleteJobApplicationMasterDetails(Integer jobApplicationId) {
//        try {
//            jobApplicationDao.deleteByJobApplicationId(jobApplicationId);
//            return true;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return false;
//        }
//    }
//}
