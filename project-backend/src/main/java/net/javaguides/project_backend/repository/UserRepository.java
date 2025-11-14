package net.javaguides.project_backend.repository;

import net.javaguides.project_backend.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserModel, Integer> {

    // Dùng để kiểm tra email tồn tại (thay thế cho findOne({ where: { email } }))
    Optional<UserModel> findByEmail(String email);

    // Cập nhật thông tin profile (không bao gồm email và ảnh)
    @Transactional
    @Modifying
    @Query(value = "UPDATE users SET full_name = :fullName, phone_number = :phoneNumber, gender = :gender, role_id = :roleId, updated_at = CURRENT_TIMESTAMP WHERE id = :id", nativeQuery = true)
    int updateUserProfile(@Param("id") Integer id,
                          @Param("fullName") String fullName,
                          @Param("phoneNumber") String phoneNumber,
                          @Param("gender") Boolean gender,
                          @Param("roleId") String roleId);

    // Cập nhật email sau khi xác thực OTP
    @Transactional
    @Modifying
    @Query(value = "UPDATE users SET email = :email, updated_at = CURRENT_TIMESTAMP WHERE id = :id", nativeQuery = true)
    int updateUserEmail(@Param("id") Integer id, @Param("email") String email);

    // Cập nhật ảnh đại diện
    @Transactional
    @Modifying
    @Query(value = "UPDATE users SET image = :image, updated_at = CURRENT_TIMESTAMP WHERE id = :id", nativeQuery = true)
    int updateUserImage(@Param("id") Integer id, @Param("image") String imageUrl);

    // Cập nhật mật khẩu (cho chức năng reset password)
    @Transactional
    @Modifying
    @Query(value = "UPDATE users SET password = :hashedPassword, updated_at = CURRENT_TIMESTAMP WHERE email = :email", nativeQuery = true)
    int updatePasswordByEmail(@Param("email") String email, @Param("hashedPassword") String hashedPassword);
}