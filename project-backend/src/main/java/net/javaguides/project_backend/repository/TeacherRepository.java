package net.javaguides.project_backend.repository;

import net.javaguides.project_backend.model.TeacherModel;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

// Đã bỏ JpaSpecificationExecutor
public interface TeacherRepository extends JpaRepository<TeacherModel, Integer> { 

    Optional<TeacherModel> findByUserInfo_Id(Long userId);
    void deleteByUserInfo_Id(Long userId);
    
    @Query("SELECT t FROM TeacherModel t JOIN FETCH t.userInfo u WHERE u.roleId = 'R1'")
    List<TeacherModel> findTeachersBasicList();

    // 1. Câu query cho PHÂN TRANG (getAllTeachers)
    @Query("SELECT t FROM TeacherModel t JOIN t.userInfo u LEFT JOIN t.addressInfo a " +
           "WHERE u.roleId = 'R1' " +
           "AND (:name IS NULL OR u.fullName LIKE %:name%) " +
           "AND (:specialty IS NULL OR t.specialty LIKE %:specialty%) " +
           "AND (:gender IS NULL OR u.gender = :gender)")
    Page<TeacherModel> findTeachersWithFilters(
            @Param("name") String name, 
            @Param("specialty") String specialty, 
            @Param("gender") Boolean gender, 
            Pageable pageable
    );

    // 2. Câu query cho XUẤT EXCEL (lấy tất cả, không phân trang)
    @Query("SELECT t FROM TeacherModel t JOIN t.userInfo u LEFT JOIN t.addressInfo a " +
           "WHERE u.roleId = 'R1' " +
           "AND (:name IS NULL OR u.fullName LIKE %:name%) " +
           "AND (:specialty IS NULL OR t.specialty LIKE %:specialty%) " +
           "AND (:gender IS NULL OR u.gender = :gender)")
    List<TeacherModel> findTeachersWithFiltersList( // Đổi tên để không bị trùng
            @Param("name") String name, 
            @Param("specialty") String specialty, 
            @Param("gender") Boolean gender
    );
}