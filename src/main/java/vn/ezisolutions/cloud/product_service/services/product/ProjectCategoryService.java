package vn.ezisolutions.cloud.product_service.services.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;
import org.springframework.validation.ObjectError;
import vn.ezisolutions.cloud.product_service.core.BasePagination;
import vn.ezisolutions.cloud.product_service.core.exceptions.CustomValidationException;
import vn.ezisolutions.cloud.product_service.documents.product.ProjectCategory;
import vn.ezisolutions.cloud.product_service.dto.base.requests.PaginationRequest;
import vn.ezisolutions.cloud.product_service.dto.base.requests.ProjectCategoryCreateRequest;
import vn.ezisolutions.cloud.product_service.dto.base.requests.ProjectCategoryUpdateRequest;
import vn.ezisolutions.cloud.product_service.dto.base.responses.ProjectCategoryResponse;
import vn.ezisolutions.cloud.product_service.enums.CategoryType;
import vn.ezisolutions.cloud.product_service.repositories.product.ProjectCategoryRepository;
import vn.ezisolutions.cloud.product_service.repositories.product.ProjectRepository;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class ProjectCategoryService {
    @Autowired
    private ProjectCategoryRepository repository;
    @Autowired
    private ProjectRepository projectRepository;
    @Autowired
    private ProjectService projectService;

    public ProjectCategory create(ProjectCategoryCreateRequest request) {
        if (repository.existsByName(request.getName())) {
            List<ObjectError> errors = new ArrayList<>();
            errors.add(new ObjectError("name", "Tên danh mục '" + request.getName() + "' đã tồn tại"));
            throw new CustomValidationException(errors);
        }

        List<ProjectCategory.SchemaFieldDenifition> schemaFieldDenifition = new ArrayList<>();
        if (request.getSchemaDefinition() != null) {
            schemaFieldDenifition = request.getSchemaDefinition().stream()
                    .map(item -> {
                        ProjectCategory.SchemaFieldDenifition def = new ProjectCategory.SchemaFieldDenifition();
                        def.setLabel(item.getLabel());
                        def.setType(item.getType());
                        def.setIsrequired(item.getIsRequired());
                        def.setPlaceholder(item.getPlaceholder());
                        def.setNote(item.getNote());
                        def.setOptions(item.getOptions());
                        def.setFieldKey(toSnakeCase(item.getLabel()));
                        return def;
                    }).collect(Collectors.toList());
        }

        ProjectCategory category = ProjectCategory.builder()
                .name(request.getName())
                .type(request.getType())
                .description(request.getDescription())
                .schemaDenifition(schemaFieldDenifition)
                .build();
        return repository.save(category);
    }

    public BasePagination<ProjectCategoryResponse> getAll(PaginationRequest request, CategoryType type) {
        org.springframework.data.domain.Page<ProjectCategory> pageData;
        String keyword = request.getKeyword() != null ? request.getKeyword() : "";

        if (type != null) {
            pageData = repository.findAllByNameLikeIgnoreCaseAndType(keyword, type, request.getPageable());
        } else {
            pageData = repository.findAllByNameLikeIgnoreCase(keyword, request.getPageable());
        }

        List<ProjectCategoryResponse> responseList = pageData.getContent().stream().map(cat -> {
            int fieldCount = (cat.getSchemaDenifition() != null) ? cat.getSchemaDenifition().size() : 0;
            long projectCount = projectRepository.countByCategoryId(cat.getId());

            return ProjectCategoryResponse.builder()
                    .id(cat.getId())
                    .name(cat.getName())
                    .description(cat.getDescription())
                    .fieldCount(fieldCount)
                    .projectCount(projectCount)
                    .createdAt(cat.getCreatedAt())
                    .updatedAt(cat.getUpdatedAt())
                    .build();
        }).collect(Collectors.toList());

        return new BasePagination<>(new PageImpl<>(responseList, request.getPageable(), pageData.getTotalElements()));
    }

    private String toSnakeCase(String str) {
        if (str == null)
            return "";
        String temp = Normalizer.normalize(str, Normalizer.Form.NFD);
        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        String noAccent = pattern.matcher(temp).replaceAll("").toLowerCase().replaceAll("đ", "d");
        return noAccent.trim().replaceAll("[^a-z0-9\\s]", "").replaceAll("\\s+", "_");
    }

    @Autowired
    private MongoTemplate mongoTemplate;

    public void delete(String id) {
        if (!repository.existsById(id)) {
            throw new CustomValidationException(List.of(new ObjectError("id", "Danh mục không tồn tại")));
        }
        long projectCount = projectRepository.countByCategoryId(id);
        if (projectCount > 0) {
            throw new CustomValidationException(List.of(new ObjectError("id", "Không thể xóa danh mục đã có dự án")));
        }
        repository.deleteById(id);
    }

    public ProjectCategory update(String id, ProjectCategoryUpdateRequest request) {
        if (!repository.existsById(id)) {
            throw new CustomValidationException(List.of(new ObjectError("id", "Danh mục không tồn tại")));
        }
        if (repository.existsByName(request.getName())) {
            ProjectCategory existing = repository
                    .findAllByNameLikeIgnoreCase(request.getName(), Pageable.unpaged())
                    .getContent().stream().findFirst().orElse(null);
            if (existing != null && !existing.getId().equals(id)) {
                throw new CustomValidationException(
                        List.of(new ObjectError("name", "Tên danh mục '" + request.getName() + "' đã tồn tại")));
            }
        }
        Query query = new Query(Criteria.where("id").is(id));
        Update update = new Update();
        update.set("name", request.getName());
        update.set("description", request.getDescription());
        update.currentDate("updatedAt");
        mongoTemplate.updateFirst(query, update, ProjectCategory.class);
        return repository.findById(id).orElseThrow();
    }
}