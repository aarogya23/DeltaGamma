package com.DeltaGamma.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.DeltaGamma.Model.InboxClass;

public interface InboxRepository extends JpaRepository<InboxClass, Integer> {

}
