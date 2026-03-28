package com.jobscreenshotagent.jobscreenshotagent;
import com.jobscreenshotagent.jobscreenshotagent.service.AgentService;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JobScreenshotAgentApplication implements CommandLineRunner {

    private final AgentService agentService;

    public JobScreenshotAgentApplication(AgentService agentService) {
        this.agentService = agentService;
    }

    public static void main(String[] args) {
        SpringApplication.run(JobScreenshotAgentApplication.class, args);
    }

    @Override
    public void run(String... args) {
        agentService.execute();
    }
}