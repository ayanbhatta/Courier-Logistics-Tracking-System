package com.managementApp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.managementApp.repository.DeliveryAgentRepository;

@Service
public class DeliveryAgentService {

	@Autowired
	DeliveryAgentRepository deliveryAgentRepository;
}
