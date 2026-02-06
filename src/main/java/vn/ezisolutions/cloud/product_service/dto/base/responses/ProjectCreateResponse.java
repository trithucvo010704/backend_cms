package vn.ezisolutions.cloud.product_service.dto.base.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.ezisolutions.cloud.product_service.core.BaseConverter;
import vn.ezisolutions.cloud.product_service.documents.product.Project;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectCreateResponse {
    protected String id;
    protected String name;
    protected String createdBy;
    protected String description;

    public static ProjectCreateResponse fromProject(Project project) {
        return BaseConverter.convert(project, ProjectCreateResponse.class);
    }
}
