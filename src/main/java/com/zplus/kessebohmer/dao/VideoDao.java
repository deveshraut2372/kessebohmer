package com.zplus.kessebohmer.dao;//package com.zplus.dao;
//
//
//import com.zplus.kessebohmer.model.VideoMaster;
//
//import org.springframework.data.jpa.repository.Modifying;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.List;
//
//@Repository
//public interface VideoDao extends JpaRepository<VideoMaster,Integer> {
//    List findAllByVideoStatus(String active);
//
//
//    @Transactional
//    @Modifying
//    @Query("delete from VideoMaster as vm where vm.videoId=:videoId")
//    void deleteByAudioId(@Param("videoId") Integer videoId);
//}
