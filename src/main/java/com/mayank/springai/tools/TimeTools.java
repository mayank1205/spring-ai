package com.mayank.springai.tools;

import java.time.LocalTime;
import java.time.ZoneId;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component 
public class TimeTools {
    private final Logger LOGGER = LoggerFactory.getLogger(TimeTools.class);

    @Tool(name="getCurrentLocalTime", description="Get the current local time in the user's timezone")
    String getCurrentLocalTime() {
        LOGGER.info("Getting current local time");
        return LocalTime.now().toString();
    }

    @Tool(name="getCurrentTime", description="Get the current time in a specific timezone")
    String getCurrentTime(@ToolParam(description="The timezone to get the current time for") String timezone) {
        LOGGER.info("Returning current time for timezone: {}", timezone);
        return LocalTime.now(ZoneId.of(timezone)).toString();
    }
}
