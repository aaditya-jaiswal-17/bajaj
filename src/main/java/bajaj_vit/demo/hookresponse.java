package bajaj_vit.demo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class WebhookResponse {

    private String webhookURL;
    private String accessToken;
}
