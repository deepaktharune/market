package com.contus.applicationn.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.contus.application.dto.EmployeeResponseDTO;
import com.contus.applicationn.model.Apple;

import com.contus.applicationn.service.MarketSer;

@RestController
@RequestMapping("/fruits")
public class AppleController {
	
@Autowired
private	MarketSer marketser;

	
@GetMapping("/wel")
	String apple() {
	return "welcome";	
}
@GetMapping("/{id}")
ResponseEntity<Apple> orange(@PathVariable int id) {
return new ResponseEntity<>(marketser.getapplebyid(id),HttpStatus.ACCEPTED);
}

@GetMapping
String grapes(@RequestParam("grapes") int id) {
return "hiii  "+id;}
@GetMapping("/create")
String  create (@RequestParam String username,@RequestParam int pass) {
	return "create  "+username+" "+pass;
}
@PostMapping("/create")
ResponseEntity<Apple> create1(@RequestBody Apple apple) {
	
	return new ResponseEntity<>(marketser.createapple(apple),HttpStatus.CREATED);
}
@DeleteMapping("/{id}")
String del(@PathVariable int id) {
	marketser.deletebyid(id);
	return "deleted success";
}
@PutMapping("/{id}")
String update(@PathVariable int id) {
	return "updaten"+id; 
}

@GetMapping("/getall")
ResponseEntity<List<Apple>>  getall() {
	return new ResponseEntity<List<Apple>>(marketser.getall(),HttpStatus.OK);
}

@PutMapping
ResponseEntity<Apple> updateapple(@RequestBody Apple apple){
	return  new ResponseEntity<Apple>(marketser.update(apple),HttpStatus.ACCEPTED);
}

@GetMapping("/page")
ResponseEntity<Page<Apple>> pageee(@RequestParam int page,@RequestParam int size){
	return new ResponseEntity<>(marketser.getpage(page,size),HttpStatus.OK);
}
@GetMapping("/call")
public EmployeeResponseDTO call() {
    return marketser.callServiceB();
}
}
