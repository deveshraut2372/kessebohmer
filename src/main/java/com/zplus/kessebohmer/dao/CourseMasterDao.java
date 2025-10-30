package com.zplus.kessebohmer.dao;//package com.zplus.dao;
//
//
//import com.zplus.kessebohmer.model.CourseMaster;
//
//import org.springframework.data.jpa.repository.Modifying;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.transaction.annotation.Transactional;
//
//public interface CourseMasterDao extends JpaRepository<CourseMaster,Integer> {
//    @Transactional
//    @Modifying
//    @Query("delete from CourseMaster as cm where cm.courseId=:courseId")
//    void deleteCourseMaster(@Param("courseId") Integer courseId);
//}
