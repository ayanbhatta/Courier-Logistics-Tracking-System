package com.managementApp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.managementApp.repository.TrackingHistoryRepository;

@Service
public class TrackingHistoryService {

	@Autowired
	TrackingHistoryRepository trackingHistoryRepository;
}
