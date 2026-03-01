package com.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.entity.Message;

public interface ContactRepo extends JpaRepository<Message, Long> {

}