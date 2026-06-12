package api.models.response;

import api.models.response.nested.GetStatusOrder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetOrderStatusResponseDto {

    private GetStatusOrder order;
}
