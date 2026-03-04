package vn.ezisolutions.cloud.product_service.dto.base.requests;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.ezisolutions.cloud.product_service.core.AuthorizedUser;
import vn.ezisolutions.cloud.product_service.core.BaseConverter;
import vn.ezisolutions.cloud.product_service.documents.product.Project;
import vn.ezisolutions.cloud.product_service.enums.ProjectStatus;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectCreateRequest {
    @NotEmpty(message = "Tên dự án không được để trống")
    protected String name;
    protected String description;
    protected AuthorizedUser owner;
    @JsonProperty("category_id")
    @NotEmpty(message = "Category ID không được để trống")
    private String categoryId;
    @JsonProperty("dynamic_data")
    private Map<String, Object> dynamicData;

    public Project toProject() {
        Project target = BaseConverter.convert(this, Project.class);
        if (this.getOwner() != null) {
            target.setCreatedBy(this.getOwner().getUsername());
            target.setOwnerId(this.getOwner().getId());
        }
        target.setStatus(ProjectStatus.PENDING);
        target.setCategoryId(this.categoryId);
        target.setDynamicData(this.dynamicData);
        return target;
    }
}
