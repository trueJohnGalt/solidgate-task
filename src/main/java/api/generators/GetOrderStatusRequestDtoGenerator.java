package api.generators;

import api.models.request.GetOrderStatusRequestDto;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class GetOrderStatusRequestDtoGenerator {

    public static GetOrderStatusRequestDto generateGetOrderStatusRequestDto(String orderId) {
        return GetOrderStatusRequestDto.builder()
            .orderId(orderId)
            .build();
    }
}
