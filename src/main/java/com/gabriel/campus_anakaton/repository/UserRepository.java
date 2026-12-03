package com.gabriel.campus_anakaton.repository;


import com.gabriel.campus_anakaton.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {


    @Query(
            value = "SELECT user.* FROM users AS user " +
                    "WHERE user.name = :name AND user.email = :email",
            nativeQuery = true
    )
    Optional<User> findByUser(@Param("name") String name, @Param("email") String email);

    boolean existsByEmail(String email);

    @Query(
            value = "SELECT user.* FROM users user " +
                    "WHERE user.email = :email",
            nativeQuery = true
    )
    Optional<User> findByUserEmail(String email);

    @Query(
            value = "SELECT user.* FROM users AS user " +
                    "INNER JOIN user_roles AS user ON user_id = user.user_id " +
                    "INNER JOIN roles AS role ON role.id = role.role_id " +
                    "WHERE role.name = :name",
            nativeQuery = true
    )
    List<User> findByRolesNative(@Param("name") String name);
}
