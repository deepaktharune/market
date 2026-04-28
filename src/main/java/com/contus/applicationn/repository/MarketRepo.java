package com.contus.applicationn.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.contus.applicationn.model.Apple;

public interface MarketRepo extends JpaRepository<Apple,Integer>{


}
