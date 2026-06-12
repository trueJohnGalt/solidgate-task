package api.models.request.nested;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreatePageOrder {

    private String orderId;
    private int amount;
    private String currency;
    private String orderDescription;
}
