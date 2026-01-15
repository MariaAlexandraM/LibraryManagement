package com.example.project.repository;

import com.example.project.model.BorrowDetails;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BorrowDetailsRepository extends CrudRepository<BorrowDetails, Long> {
    List<BorrowDetails> findByUserId(Long userId);
}
