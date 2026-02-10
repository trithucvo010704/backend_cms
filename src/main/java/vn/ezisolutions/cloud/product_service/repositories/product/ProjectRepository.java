package vn.ezisolutions.cloud.product_service.repositories.product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import vn.ezisolutions.cloud.product_service.documents.product.Project;

@Repository
public interface ProjectRepository extends MongoRepository<Project, String> {
    long countByCategoryId(String categoryId);

    Page<Project> findByCategoryId(String categoryId, Pageable pageable);
}
