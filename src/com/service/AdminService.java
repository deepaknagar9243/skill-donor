

package com.service;

import com.dao.AdminDao;
import com.model.AdminModel;

public class AdminService {
    private AdminDao ad = new AdminDao();
    
    public boolean registerAdmin(AdminModel admin) throws Exception {
        return ad.registerAdmin(admin);
    }

    public boolean login(String username, String password) throws Exception {
        return ad.login(username, password);
    }
}
