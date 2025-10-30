package com.zplus.kessebohmer.dao;//package com.zplus.dao;
//
//
//import com.zplus.kessebohmer.model.PortfolioMaster;
//
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//
//import java.util.List;
//
//public interface PortfolioDao extends JpaRepository<PortfolioMaster,Integer> {
//
//
//    @Query("select pm from PortfolioMaster as pm where pm.status='Active'")
//    List<PortfolioMaster> findByPoryfolioStatus();
//
//    @Query("select pm from PortfolioMaster as pm where (pm.projectType like %:searchText% )")
//    List<PortfolioMaster> searchTopicWiseList(@Param("searchText") String searchText);
//
//    boolean existsByProjectType(String projectType);
//}
