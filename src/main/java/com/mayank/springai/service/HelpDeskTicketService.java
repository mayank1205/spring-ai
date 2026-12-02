package com.mayank.springai.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.mayank.springai.entity.HelpDeskTicket;
import com.mayank.springai.model.TicketRequest;
import com.mayank.springai.repository.HelpDeskTicketRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor
public class HelpDeskTicketService {
    private static final Logger Logger = LoggerFactory.getLogger(HelpDeskTicketService.class);
    private final HelpDeskTicketRepository helpDeskTicketRepository;

    public HelpDeskTicket createTicket(String username, TicketRequest ticketRequest) {
        Logger.info("Creating help desk ticket for user: {}", username);
        HelpDeskTicket ticket = HelpDeskTicket.builder()
                .username(username)
                .createdAt(LocalDateTime.now())
                .status("OPEN")
                .eta(LocalDateTime.now().plusDays(7))
                .issue(ticketRequest.issue())
                .build();
        Logger.info("Help desk ticket created successfully for user: {}", username);
        return helpDeskTicketRepository.save(ticket);
    }

    public List<HelpDeskTicket> getTicketsByUsername(String username) {
        Logger.info("Fetching help desk tickets for user: {}", username);
        List<HelpDeskTicket> tickets = helpDeskTicketRepository.findByUsername(username);
        Logger.info("Found {} help desk tickets for user: {}", tickets.size(), username);
        return tickets;
    }
}
