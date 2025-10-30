package com.zplus.kessebohmer.dao;//package com.zplus.dao;
//
//
//import com.zplus.dto.res.JobApplicationResDto;
//import com.zplus.kessebohmer.model.JobApplicationMaster;
//
//import org.springframework.data.jpa.repository.Modifying;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.Optional;
//
//public interface JobApplicationDao extends JpaRepository<JobApplicationMaster,Integer> {
//
//    @Transactional
//    @Modifying
//    @Query("delete from JobApplicationMaster as jam where jam.jobApplicationId=:jobApplicationId")
//    void deleteByJobApplicationId(@Param("jobApplicationId") Integer jobApplicationId);
//
//    @Query("select new com.zplus.dto.res.JobApplicationResDto(jam.jobApplicationId,jam.firstName,jam.lastName,jam.mobileNo,jam.address,jam.emailId,jam.resume,jam.jobProfile,jam.linkedinProfile,jam.noticePeriod)from JobApplicationMaster as jam where jam.jobApplicationId=:jobApplicationId")
//    Optional<JobApplicationResDto> getByJobApplicationId(@Param("jobApplicationId") Integer jobApplicationId);
//}
