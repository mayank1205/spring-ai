package com.mayank.springai.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mayank.springai.entity.HelpDeskTicket;

public interface HelpDeskTicketRepository extends JpaRepository<HelpDeskTicket, Long> {
    List<HelpDeskTicket> findByUsername(String username);
}
