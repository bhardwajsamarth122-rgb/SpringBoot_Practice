package in.learning.SpringSecurityDemo.service;

import in.learning.SpringSecurityDemo.Entity.Role;
import in.learning.SpringSecurityDemo.repository.RoleRepository;
import org.springframework.stereotype.Service;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public void addRole(Role role) {
        roleRepository.save(role);
    }
}
