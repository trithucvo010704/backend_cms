package vn.ezisolutions.cloud.product_service.dto.base.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProjectCategoryResponse {
    private String id;
    private String name;
    private String description;
    private int fieldCount;
    private long projectCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
