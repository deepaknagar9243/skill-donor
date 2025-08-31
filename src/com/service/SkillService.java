package com.service;

import java.util.ArrayList;
import com.dao.SkillDao;
import com.model.SkillModel;

public class SkillService {

    private SkillDao sd;

    public SkillService() {
        try {
            sd = new SkillDao();  
        } catch (Exception e) {
            e.printStackTrace(); 
        }
    }

    public void addSkill(SkillModel s) throws Exception {
        sd.addSkill(s);
    }

    public ArrayList<SkillModel> getAllSkills() throws Exception {
        return sd.getAllSkills();
    }

    public void deleteSkill(int skillId) throws Exception {
        sd.deleteSkill(skillId);
    }
}
