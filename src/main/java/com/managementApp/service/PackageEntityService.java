package com.managementApp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.managementApp.repository.PackageEntityRepository;

@Service
public class PackageEntityService {

	@Autowired
	PackageEntityRepository packageEntityRepository;
}
