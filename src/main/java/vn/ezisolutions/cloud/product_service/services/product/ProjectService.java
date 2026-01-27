package vn.ezisolutions.cloud.product_service.services.product;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.ezisolutions.cloud.product_service.core.shared.KafkaTopics;
import vn.ezisolutions.cloud.product_service.documents.product.Project;
import vn.ezisolutions.cloud.product_service.dto.events.KafkaSystemEvent;
import vn.ezisolutions.cloud.product_service.dto.base.requests.ProjectCreateRequest;
import vn.ezisolutions.cloud.product_service.dto.base.responses.ProjectCreateResponse;
import vn.ezisolutions.cloud.product_service.enums.ProjectActionEvent;
import vn.ezisolutions.cloud.product_service.listeners.KafkaProducer;
import vn.ezisolutions.cloud.product_service.repositories.product.ProjectRepository;

@Service
public class ProjectService {
    @Autowired
    private ProjectRepository repository;
    @Autowired
    private KafkaProducer producer;

    @Transactional
    public ProjectCreateResponse save(ProjectCreateRequest request) throws JsonProcessingException {
        Project project = request.toProject();
        Project savedProject = repository.save(project);
        producer.sendMessage(KafkaTopics.PRODUCT_EVENT, "project_" + project.getId(),
                KafkaSystemEvent.builder()
                        .name(ProjectActionEvent.CREATED.toString())
                        .payload(savedProject)
                        .build());
        return ProjectCreateResponse.fromProject(savedProject);
    }
}
