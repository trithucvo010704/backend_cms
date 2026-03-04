package vn.ezisolutions.cloud.product_service.dto.base.requests;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import vn.ezisolutions.cloud.product_service.enums.FieldType;

import java.util.List;
import lombok.Data;

@Data
public class ProjectCategorySchemaRequest {
    private String fieldKey;

    @NotEmpty(message = "Label không được để trống")
    private String label;

    @NotNull(message = "Kiểu dữ liệu không được để trống")
    private FieldType type;

    private Boolean isRequired = false;
    private String defaultValue;
    private String description;
    private List<String> options;
}
