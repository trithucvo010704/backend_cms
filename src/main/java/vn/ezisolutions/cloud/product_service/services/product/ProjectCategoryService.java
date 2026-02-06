package vn.ezisolutions.cloud.product_service.services.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.ObjectError;
import vn.ezisolutions.cloud.product_service.core.exceptions.CustomValidationException;
import vn.ezisolutions.cloud.product_service.documents.product.ProjectCategory;
import vn.ezisolutions.cloud.product_service.dto.base.requests.ProjectCategoryCreateRequest;
import vn.ezisolutions.cloud.product_service.enums.CategoryType;
import vn.ezisolutions.cloud.product_service.repositories.product.ProjectCategoryRepository;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
@Service
public class ProjectCategoryService {
    @Autowired
    private ProjectCategoryRepository repository ;
    public ProjectCategory create(ProjectCategoryCreateRequest request) {
        if (repository.existsByName(request.getName())) {
            List<ObjectError> errors = new ArrayList<>();
            errors.add(new ObjectError("name", "Tên danh mục '" + request.getName() + "' đã tồn tại"));
            throw new CustomValidationException(errors);
        }
        //Map du lieu
        List<ProjectCategory.SchemaFieldDenifition> schemaFieldDenifition = request.getSchemaDefinition().stream()
                .map(item->
                {
                    ProjectCategory.SchemaFieldDenifition def = new  ProjectCategory.SchemaFieldDenifition();
                    def.setLabel(item.getLabel());
                    def.setType(item.getType());
                    def.setIsrequired(item.getIsRequired());
                    def.setPlaceholder(item.getPlaceholder());
                    def.setNote(item.getNote());
                    def.setOptions(item.getOptions());

                    // Logic tự động sinh field_key: "Diện Tích" -> "dien_tich"
                    def.setFieldKey(toSnakeCase(item.getLabel()));
                    return def;

                }).collect(Collectors.toList());
        ProjectCategory category = ProjectCategory.builder()
                .name(request.getName())
                .type(request.getType())
                .description(request.getDescription())
                .schemaDenifition(schemaFieldDenifition)
                .build();
        return repository.save(category);
    }

    public List<ProjectCategory> getList(CategoryType type){
        if( type ==null) {
            return repository.findAll();
        }
        return repository.findByType(type);
    }
    private String toSnakeCase(String str) {
        if (str == null) return "";
        String temp = Normalizer.normalize(str, Normalizer.Form.NFD);
        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        String noAccent = pattern.matcher(temp).replaceAll("").toLowerCase().replaceAll("đ", "d");
        return noAccent.trim().replaceAll("[^a-z0-9\\s]", "").replaceAll("\\s+", "_");
    }
}
