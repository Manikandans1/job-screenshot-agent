package com.jobscreenshotagent.jobscreenshotagent.model;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobResult {
    private String url;
    private String screenshotPath;
    private String errorMessage;
    private boolean success;
}