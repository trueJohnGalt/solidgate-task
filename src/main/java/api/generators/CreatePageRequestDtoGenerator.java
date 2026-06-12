package api.generators;

import api.models.request.CreatePageRequestDto;
import api.models.request.nested.CreatePageOrder;
import api.models.request.nested.PageCustomization;
import java.util.UUID;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import utils.FakerUtils;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class CreatePageRequestDtoGenerator {

    public static CreatePageRequestDto generateCreatePageRequestDto() {
        return CreatePageRequestDto.builder()
            .order(generateCreatePageOrder())
            .pageCustomization(generatePageCustomization())
            .build();
    }

    private static CreatePageOrder generateCreatePageOrder() {
        return CreatePageOrder.builder()
            .orderId(UUID.randomUUID().toString())
            .orderDescription("Order " + FakerUtils.get().commerce().productName())
            .amount(FakerUtils.get().number().numberBetween(100, 10_000))
            .currency(FakerUtils.get().options().option("EUR", "USD", "GBP"))
            .build();
    }

    private static PageCustomization generatePageCustomization() {
        return PageCustomization.builder()
            .publicName(FakerUtils.get().company().name())
            .orderDescription("Order " + FakerUtils.get().commerce().productName())
            .orderTitle("Order for " + FakerUtils.get().commerce().department())
            .build();
    }
}
