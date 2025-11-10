package com.DeltaGamma.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.DeltaGamma.Model.ImageClass;

public interface ImageRepository extends JpaRepository<ImageClass, Integer> {

}
