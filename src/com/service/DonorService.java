package com.service;

import com.dao.DonorDao;
import com.model.DonorModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DonorService {

    private DonorDao donorDao;

    public DonorService() {
        try {
            donorDao = new DonorDao();  
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addDonor(DonorModel donor) throws Exception {
        donorDao.addDonor(donor);
    }
    
    

    public ArrayList<DonorModel> getAllDonors() throws Exception {
        return donorDao.getAllDonors();
    }
    
    

    public List<DonorModel> getDonor(int id) throws Exception {
        return donorDao.getDonor(id);
    }
    
    
    
    public List<DonorModel> getDonorByH(String higher_qualification) throws Exception{
    	return donorDao.getDonorByH(higher_qualification);
    }
    
    
    

    public void deleteDonor(int id) throws Exception {
        donorDao.deleteDonor(id);
    }
    
    public Map<String, Integer> getDonorCountByQualification() throws Exception {
        return  donorDao.getDonorCountByQualification();
    }

    public Map<String, Integer> getDonorCountByCity() throws Exception {
        return donorDao.getDonorCountByCity();
    }
    
    public void updateDonorPhone(int donorId, String newPhone) throws Exception {
        donorDao.updateDonorPhoneById(donorId, newPhone);
    }
    
    public void updateDonor(DonorModel d) throws Exception {
        donorDao.updateDonor(d);
    }
    
    
    

}
