package com.managementApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.managementApp.entity.PackageEntity;

@Repository
public interface PackageEntityRepository extends JpaRepository<PackageEntity, Integer> {

}
