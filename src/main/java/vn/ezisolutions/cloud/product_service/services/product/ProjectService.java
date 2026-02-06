package vn.ezisolutions.cloud.product_service.services.product;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.ObjectError;
import vn.ezisolutions.cloud.product_service.core.exceptions.CustomValidationException;
import vn.ezisolutions.cloud.product_service.core.shared.KafkaTopics;
import vn.ezisolutions.cloud.product_service.documents.product.Project;
import vn.ezisolutions.cloud.product_service.documents.product.ProjectCategory;
import vn.ezisolutions.cloud.product_service.dto.events.KafkaSystemEvent;
import vn.ezisolutions.cloud.product_service.dto.base.requests.ProjectCreateRequest;
import vn.ezisolutions.cloud.product_service.dto.base.responses.ProjectCreateResponse;
import vn.ezisolutions.cloud.product_service.enums.ProjectActionEvent;
import vn.ezisolutions.cloud.product_service.listeners.KafkaProducer;
import vn.ezisolutions.cloud.product_service.repositories.product.ProjectCategoryRepository;
import vn.ezisolutions.cloud.product_service.repositories.product.ProjectRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class ProjectService {
    @Autowired
    private ProjectRepository repository;
    @Autowired
    private KafkaProducer producer;
    @Autowired
    private ProjectCategoryRepository categoryRepository;

    public Page<Project> getProjectsByCategory(String categoryId, Pageable pageable) {
        return repository.findByCategoryId(categoryId, pageable);
    }

    @Transactional
    public ProjectCreateResponse save(ProjectCreateRequest request) throws JsonProcessingException {
        ProjectCategory category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));
        validateDynamicData(category, request.getDynamicData());
        Project project = request.toProject();
        Project savedProject = repository.save(project);
        producer.sendMessage(KafkaTopics.PRODUCT_EVENT, "project_" + project.getId(),
                KafkaSystemEvent.builder()
                        .name(ProjectActionEvent.CREATED.toString())
                        .payload(savedProject)
                        .build());
        return ProjectCreateResponse.fromProject(savedProject);

    }
    public void validateDynamicData(ProjectCategory category , Map<String,Object> data )
        throws CustomValidationException{
        if(category.getSchemaDenifition() == null || category.getSchemaDenifition().isEmpty()){
            return;
        }
        List<Object> errors = new ArrayList<>();
        for(ProjectCategory.SchemaFieldDenifition fieldDef : category.getSchemaDenifition()){
            if(Boolean.TRUE.equals(fieldDef.getIsrequired())){
                if(data ==null || !data.containsKey(fieldDef.getFieldKey()) || data.get(fieldDef.getFieldKey()) == null){
                    errors.add(new ObjectError(fieldDef.getFieldKey(),"Trường ' "+ fieldDef.getLabel()+"' là bắt buộc"));
                }
            }
        }
    }



}
