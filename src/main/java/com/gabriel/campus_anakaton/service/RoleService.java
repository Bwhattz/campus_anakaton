package com.gabriel.campus_anakaton.service;

import com.gabriel.campus_anakaton.error.RoleNotFoundException;
import com.gabriel.campus_anakaton.model.Role;
import com.gabriel.campus_anakaton.model.User;
import com.gabriel.campus_anakaton.repository.RoleRepository;
import com.gabriel.campus_anakaton.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class RoleService {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;

    public RoleService(RoleRepository roleRepository, UserRepository userRepository) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Role save(Role save) {
        return roleRepository.save(save);
    }

    @Transactional(readOnly = true)
    public List<Role> findAll() {
        return roleRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Role> findByRole(String nameRole) {
        return roleRepository.findByRole(nameRole);
    }

    @Transactional(readOnly = true)
    public List<User> findAllRoles(Long id) {
        return roleRepository.findAllRolesByUser(id);
    }

    @Transactional
    public Role update(Role role) {

        Role foundRole = roleRepository.findById(role.getId())
                .orElseThrow(() -> new RoleNotFoundException("Este perfil de acesso não existe"));

        foundRole.update(role);

        return roleRepository.save(foundRole);
    }

    @Transactional
    public void delete(Long id) {

        if(!roleRepository.existsById(id)) {
            throw new RoleNotFoundException("Este perfil de acesso não existe para ser excluído");
        }

        roleRepository.deleteById(id);
    }
}
