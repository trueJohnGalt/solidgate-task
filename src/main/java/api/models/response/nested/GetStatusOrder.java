package api.models.response.nested;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetStatusOrder {

    private String orderId;
    private int amount;
    private String currency;
    private String orderDescription;
    private String status;
}
