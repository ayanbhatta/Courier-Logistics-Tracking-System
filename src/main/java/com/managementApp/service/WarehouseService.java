package com.managementApp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.managementApp.repository.WarehouseRepository;

@Service
public class WarehouseService {

	@Autowired
	WarehouseRepository warehouseRepository;
}
