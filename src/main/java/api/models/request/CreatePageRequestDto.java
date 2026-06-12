package api.models.request;

import api.models.request.nested.CreatePageOrder;
import api.models.request.nested.PageCustomization;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreatePageRequestDto {

    private CreatePageOrder order;
    private PageCustomization pageCustomization;
}
