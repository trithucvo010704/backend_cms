package vn.ezisolutions.cloud.product_service.dto.base.requests;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.ezisolutions.cloud.product_service.core.AuthorizedUser;
import vn.ezisolutions.cloud.product_service.core.BaseConverter;
import vn.ezisolutions.cloud.product_service.documents.product.Project;
import vn.ezisolutions.cloud.product_service.enums.ProjectStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectCreateRequest {
    @NotEmpty(message = "Tên dự án không được để trống")
    protected String name;
    protected String description;
    protected AuthorizedUser owner;

    public Project toProject() {
        Project target = BaseConverter.convert(this, Project.class);
        if (this.getOwner() != null) {
            target.setCreatedBy(this.getOwner().getUsername());
            target.setOwnerId(this.getOwner().getId());
        }
        target.setStatus(ProjectStatus.PENDING);
        return target;
    }
}
