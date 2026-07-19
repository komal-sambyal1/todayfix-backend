package com.todayfix.controller;

import com.todayfix.entity.Business;
import com.todayfix.service.BusinessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/business")
@CrossOrigin(origins = {
    "http://localhost:5173",
    "https://todayfix-frontend.vercel.app"
})
public class BusinessController {

    @Autowired
    private BusinessService service;

    @PostMapping("/save")
    public Business save(@RequestBody Business business) {
        return service.saveBusiness(business);
    }

    @GetMapping("/all")
    public List<Business> getAll() {
        return service.getAllBusinesses();
    }

    @GetMapping("/{id}")
    public Business getOne(@PathVariable Long id) {
        return service.getBusiness(id);
    }
    @GetMapping("/search")
public List<Business> searchBusiness(
        @RequestParam String category,
        @RequestParam String city) {

    return service.searchBusiness(category, city);
}
@DeleteMapping("/delete/{id}")
public String deleteBusiness(@PathVariable Long id) {

    service.deleteBusiness(id);

    return "Business Deleted Successfully";
}
@GetMapping("/city/{city}")
public List<Business> getBusinessByCity(@PathVariable String city) {
    return service.getBusinessesByCity(city);
}
}