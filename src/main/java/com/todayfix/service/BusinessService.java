package com.todayfix.service;

import com.todayfix.entity.Business;
import com.todayfix.repository.BusinessRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BusinessService {

    @Autowired
    private BusinessRepository repository;

    public Business saveBusiness(Business business) {
        return repository.save(business);
    }

    public List<Business> getAllBusinesses() {
        return repository.findAll();
    }

    public Business getBusiness(Long id) {
        return repository.findById(id).orElse(null);
    }
    public List<Business> searchBusiness(String category, String city) {
    return repository.findByCategoryAndCity(category, city);
}
    public void deleteBusiness(Long id) {
    repository.deleteById(id);
}
    public List<Business> getBusinessesByCity(String city) {
    return repository.findByCity(city);
}

}