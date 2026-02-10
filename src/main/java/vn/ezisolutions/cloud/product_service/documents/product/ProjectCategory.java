package vn.ezisolutions.cloud.product_service.documents.product;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.MongoId;
import vn.ezisolutions.cloud.product_service.enums.CategoryType;
import vn.ezisolutions.cloud.product_service.enums.FieldType;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "project_categories")
public class ProjectCategory {

    @MongoId
    private String id;

    private String name;

    private CategoryType type ;
    private String description;

    @Field(name = "schema_definition")
    private List<SchemaFieldDenifition> schemaDenifition ;
    @CreatedDate
    @Field(name = "created_at")
    @JsonProperty("created_at")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Field(name = "updated_at")
    @JsonProperty("updated_at")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;

    public enum TokenStatus {
        ACTIVE, INACTIVE, EXPIRED
    }

    // Class Inner cho truong dong
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SchemaFieldDenifition {
        @Field(name = "field_key")
        private String fieldKey;
        private String label ;
        private FieldType type ;
        @Field(name = "is_required")
        private Boolean isrequired ;
//        private String placeholder;
//        private String note ;
        @Field(name = "default_value")
        private String defaultValue ;
        private String description ;
        private List<String> options ; // Danh cho select


    }
}
