package com.service;

import java.util.List;

import com.dao.LearnerDao;
import com.model.LearnerModel;

public class LearnerService {
    LearnerDao ld = new LearnerDao();

    public void addLearner(LearnerModel l) throws Exception {
        ld.addLearner(l);
    }

    public List<LearnerModel> getAllLearners() throws Exception {
        return ld.getAllLearners();
    }

    public LearnerModel getLearnerById(int donor_id) throws Exception {
        return ld.getLearnerById(donor_id);
    }

    public void updateLearner(LearnerModel l) throws Exception {
        ld.updateLearner(l);
    }

    public void deleteLearner(int donor_id) throws Exception {
        ld.deleteLearner(donor_id);
    }
}
