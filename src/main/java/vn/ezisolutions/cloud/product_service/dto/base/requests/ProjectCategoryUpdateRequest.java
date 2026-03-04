package vn.ezisolutions.cloud.product_service.dto.base.requests;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class ProjectCategoryUpdateRequest {
    @NotEmpty(message = "Tên danh mục không được để trống")
    private String name;

    private String description;
}
