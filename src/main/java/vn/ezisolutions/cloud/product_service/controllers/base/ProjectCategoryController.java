package vn.ezisolutions.cloud.product_service.controllers.base;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.ezisolutions.cloud.product_service.core.BaseResponse;
import vn.ezisolutions.cloud.product_service.dto.base.requests.ProjectCategoryCreateRequest;
import vn.ezisolutions.cloud.product_service.services.product.ProjectCategoryService;

@RestController
@RequestMapping("/base/project-categories")
public class ProjectCategoryController {

    @Autowired
    private ProjectCategoryService service;

    @PostMapping
    public BaseResponse create(@RequestBody @Valid ProjectCategoryCreateRequest request) {
        return BaseResponse.success(service.create(request));
    }
}