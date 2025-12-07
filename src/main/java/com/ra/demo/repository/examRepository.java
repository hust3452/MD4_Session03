package com.ra.demo.repository;

import com.ra.demo.model.entity.Exam;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface examRepository extends JpaRepository<Exam,Long> {
    @Query("SELECT e FROM Exam e WHERE (:search is null or e.title like concat('%',:search,'%') )")
    Page<Exam> findAllAndSearch(@Param("search") String search, Pageable pageable);
}
