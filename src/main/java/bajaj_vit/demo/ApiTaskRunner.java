package bajaj_vit.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ApiTaskRunner implements CommandLineRunner {

    [
    cite_start
    ]private static final String GENERATE_WEBHOOK_URL = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";
    [
    cite

    : 9]

    @Override
    public void run(String... args) throws Exception {
        System.out.println("--- Starting Application Task ---");
        RestTemplate restTemplate = new RestTemplate();

        System.out.println("Step 1: Generating webhook...");
        WebhookResponse webhookResponse = generateWebhook(restTemplate);

        if (webhookResponse != null && webhookResponse.getAccessToken() != null) {
            System.out.println("Successfully received webhook URL and token.");
            System.out.println("Step 2: Submitting SQL solution...");
            submitSolution(restTemplate, webhookResponse);
        } else {
            System.err.println("Failed to generate webhook. Aborting task.");
        }

        System.out.println("--- Application Task Finished ---");
    }

    private WebhookResponse generateWebhook(RestTemplate restTemplate) {
        [cite_start
        ]WebhookRequest requestBody = new WebhookRequest("John Doe", "1415", "john@example.com");
        [cite:
        12
        , 13, 14]
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<WebhookRequest> entity = new HttpEntity<>(requestBody, headers);

        try {
            ResponseEntity<WebhookResponse> response = restTemplate.postForEntity(GENERATE_WEBHOOK_URL, entity, WebhookResponse.class);
            System.out.println("Webhook Generation Response: " + response.getBody());
            return response.getBody();
        } catch (Exception e) {
            System.err.println("Error during webhook generation: " + e.getMessage());
            return null;
        }
    }

    private void submitSolution(RestTemplate restTemplate, WebhookResponse webhookData) {
        [cite_start
        ]String finalSqlQuery = "SELECT p.AMOUNT AS SALARY, e.FIRST_NAME || ' ' || e.LAST_NAME AS NAME, (strftime('%Y', '2025-08-29') - strftime('%Y', e.DOB)) - (strftime('%m-%d', '2025-08-29') < strftime('%m-%d', e.DOB)) AS AGE, d.DEPARTMENT_NAME FROM PAYMENTS p JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID WHERE strftime('%d', p.PAYMENT_TIME) != '01' ORDER BY p.AMOUNT DESC LIMIT 1;";
        [cite:
        81, 82]

        [cite_start
        ]SolutionRequest solutionBody = new SolutionRequest(finalSqlQuery);
        [cite:
        31
        ]
        HttpHeaders headers = new HttpHeaders();
        [cite_start
        ]headers.setContentType(MediaType.APPLICATION_JSON);
        [cite:
        28]
        [cite_start
        ]headers.setBearerAuth(webhookData.getAccessToken());
        [cite:
        27
        ]

        HttpEntity<SolutionRequest> entity = new HttpEntity<>(solutionBody, headers);
        [cite_start
        ]String submissionUrl = webhookData.getWebhookURL();
        [cite:
        17
        ]
        
        try {
            ResponseEntity<String> response = restTemplate.postForEntity(submissionUrl, entity, String.class);
            System.out.println("Solution Submission Status: " + response.getStatusCode());
            System.out.println("Solution Submission Response: " + response.getBody());
        } catch (Exception e) {
            System.err.println("Error during solution submission: " + e.getMessage());
        }
    }
}
