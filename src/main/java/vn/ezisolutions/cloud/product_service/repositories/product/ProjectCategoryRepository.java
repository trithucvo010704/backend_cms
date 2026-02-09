package vn.ezisolutions.cloud.product_service.repositories.product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import vn.ezisolutions.cloud.product_service.documents.product.ProjectCategory;
import vn.ezisolutions.cloud.product_service.enums.CategoryType;

import java.util.List;

public interface ProjectCategoryRepository extends MongoRepository<ProjectCategory, String> {
    boolean existsByName(String name);

    Page<ProjectCategory> findAllByNameLikeIgnoreCaseAndType(String name, CategoryType type, Pageable pageable);

    Page<ProjectCategory> findAllByNameLikeIgnoreCase(String name, Pageable pageable);

}
