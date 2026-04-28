package com.contus.applicationn.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.contus.application.dto.EmployeeResponseDTO;
import com.contus.applicationn.model.Apple;
import com.contus.applicationn.repository.MarketRepo;

import lombok.extern.slf4j.Slf4j;
@Service
@Slf4j
public class MarketSer {
	@Autowired
	private MarketRepo repo;
	@Autowired
	private RestTemplate restTemplate;
	  
	
public Apple createapple(Apple apple) {
	repo.save(apple);
	log.info("sample log to test");
	return apple;
}
public Apple getapplebyid(Integer id) {
	return repo.getReferenceById(id);
}
public List<Apple> getall(){
	
	return repo.findAll();
	}


public Apple update(Apple apple) {
	return repo.save(apple);
}

public String  deletebyid(Integer id ) {
	repo.delete(getapplebyid(id));
	return "deleted succesfully";
}



public Page<Apple> getpage(int page,int size){
	PageRequest pageable=PageRequest.of(page, size);
	return repo.findAll(pageable);
}

public EmployeeResponseDTO callServiceB() {
    String url = "http://localhost:8080/api/projects/employees?page=0&size=10";
    log.info("Rest api response :{}",restTemplate.getForObject(url,EmployeeResponseDTO.class));
    return restTemplate.getForObject(url,EmployeeResponseDTO.class);
}



}
