package com.user.repository;

import com.user.entity.RecruitmentJob;
import com.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {


    User findByMobile(String mobile);

    User findByEmail(String email);

    boolean existsByEmailOrMobile(String email, String mobile);

    List<User> findByCreatedBy(long createdBy);

    List<User> findByCreatedByAndIdNot(long createdBy, Long id);

    @Query(value = "select name from department",nativeQuery = true)
    List<String> getAllDept();

    List<User> findByRole(String role);

    @Query("select u.id from User u where u.createdBy = ?1")
    List<Long> getAllUserId(long createdBy);

    @Query("SELECT u FROM User u WHERE u.isActive = true")
    List<User> findActiveUser();




}
