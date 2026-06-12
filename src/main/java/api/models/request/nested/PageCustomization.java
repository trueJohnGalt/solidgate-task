package api.models.request.nested;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PageCustomization {

    private String publicName;
    private String orderTitle;
    private String orderDescription;
}
