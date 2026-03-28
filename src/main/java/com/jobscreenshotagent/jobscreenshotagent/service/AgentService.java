package com.jobscreenshotagent.jobscreenshotagent.service;

import com.jobscreenshotagent.jobscreenshotagent.model.JobResult;
import org.slf4j.*;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AgentService {

    private static final Logger log =
            LoggerFactory.getLogger(AgentService.class);

    private final ExcelService excelService;
    private final ScreenshotService screenshotService;
    private final EmailService emailService;

    public AgentService(ExcelService excelService,
                        ScreenshotService screenshotService,
                        EmailService emailService) {
        this.excelService = excelService;
        this.screenshotService = screenshotService;
        this.emailService = emailService;
    }

    public void execute() {

        log.info("Starting Job Screenshot Agent...");

        List<String> urls = excelService.readUrls();
        List<JobResult> results = new ArrayList<>();

        for (String url : urls) {

            log.info("Processing URL: {}", url);

            try {
                String path = screenshotService.capture(url);

                log.info("Success: {}", url);

                results.add(JobResult.builder()
                        .url(url)
                        .screenshotPath(path)
                        .success(true)
                        .build());

            } catch (Exception e) {

                // Clean user-friendly log
                log.error("Failed: {} → {}", url, e.getMessage());

                // Debug log (hidden unless debug enabled)
                log.debug("Full error details:", e);

                results.add(JobResult.builder()
                        .url(url)
                        .errorMessage(e.getMessage())
                        .success(false)
                        .build());
            }
        }

        log.info("Sending email with results...");
        emailService.sendResults(results);

        log.info("Job completed successfully!");
    }
}