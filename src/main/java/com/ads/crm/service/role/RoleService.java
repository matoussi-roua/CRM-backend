package com.ads.crm.service.role;


import com.ads.crm.model.role.Role;

public interface RoleService {

    public Role fetchRoleByName(final String roleName);
}
