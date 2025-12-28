package com.prodapt.networkinventory.repository;

import com.prodapt.networkinventory.entity.Splitter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SplitterRepository
        extends JpaRepository<Splitter, Long> {

    List<Splitter> findByFdh_FdhId(Long fdhId);
}
