package vn.ezisolutions.cloud.product_service.dto.base.requests;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import vn.ezisolutions.cloud.product_service.enums.FieldType;
import vn.ezisolutions.cloud.product_service.enums.CategoryType;

import java.util.List;

@Data
public class ProjectCategoryCreateRequest {
    @NotEmpty(message = "Tên danh mục không được để trống ")
    private String name;
    @NotNull(message = "Loại danh mục không được để trống ")
    private CategoryType type;

    private String description;

    @NotEmpty(message = "Cần ít nhất một trường định nghĩa")
    private List<SchemaDefinitionRequest> schemaDefinition;

    @Data
    public static class SchemaDefinitionRequest {
        @NotEmpty(message = "Label không được để trống")
        private String label;

        @NotNull(message = "Kiểu dữ liệu không được để trống")
        private FieldType type;

        private Boolean isRequired = false;
        private String placeholder;
        private String note;
        private List<String> options;
    }
}
