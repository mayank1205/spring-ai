package com.mayank.springai.tools;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.model.ToolContext;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import com.mayank.springai.entity.HelpDeskTicket;
import com.mayank.springai.model.TicketRequest;
import com.mayank.springai.service.HelpDeskTicketService;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class HelpDeskTools {

    private static Logger LOGGER = LoggerFactory.getLogger(HelpDeskTools.class);

    private final HelpDeskTicketService helpDeskTicketService;

    @Tool(name = "createHelpDeskTicket", description = "Create a help desk ticket for the user", returnDirect = true)
    String createHelpDeskTicket(@ToolParam(description = "The issue details to create support ticket") TicketRequest ticketRequest, ToolContext toolContext) {
        String username = (String) toolContext.getContext().get("username");
        LOGGER.info("Creating help desk ticket for user: {}", username);
        HelpDeskTicket helpDeskTicket = helpDeskTicketService.createTicket(username, ticketRequest);
        return "Help desk ticket created successfully Ticket ID: " + helpDeskTicket.getId() + " for user: " + username;
    }

    @Tool(name = "getHelpDeskTicketStatus", description = "Get the status of a help desk ticket for the user")
    List<HelpDeskTicket> getHelpDeskTicketStatus(ToolContext toolContext) {
        String username = (String) toolContext.getContext().get("username");
        LOGGER.info("Getting help desk ticket status for user: {}", username);
        return helpDeskTicketService.getTicketsByUsername(username);
    }
}
