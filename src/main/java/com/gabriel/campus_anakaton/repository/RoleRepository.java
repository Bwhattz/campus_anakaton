package com.gabriel.campus_anakaton.repository;

import com.gabriel.campus_anakaton.model.Role;
import com.gabriel.campus_anakaton.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {


    @Query(
            value = "SELECT role.* FROM roles AS role " +
                    "WHERE role.role_name = :status",
            nativeQuery = true
    )
    Optional<Role> findByRole(@Param("status") String status);

    @Query(
            value = "SELECT role.* FROM roles AS role " +
                    "INNER JOIN user_roles AS user ON user.user_id " +
                    "WHERE user.role_user = :roleUser ",
            nativeQuery = true
    )
    List<User> findAllRolesByUser(@Param("roleId") Long roleId);
}
