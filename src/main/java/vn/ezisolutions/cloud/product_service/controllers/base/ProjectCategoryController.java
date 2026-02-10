package vn.ezisolutions.cloud.product_service.controllers.base;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import vn.ezisolutions.cloud.product_service.core.BaseResponse;
import vn.ezisolutions.cloud.product_service.dto.base.requests.ProjectCategoryCreateRequest;
import vn.ezisolutions.cloud.product_service.enums.CategoryType;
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

    @GetMapping
    public BaseResponse getAll(
            @ModelAttribute vn.ezisolutions.cloud.product_service.dto.base.requests.PaginationRequest paginationRequest,
            @RequestParam(required = false) CategoryType type) {
        return BaseResponse.success(service.getAll(paginationRequest, type));
    }

    @DeleteMapping("/{id}")
    public BaseResponse delete(@PathVariable String id) {
        service.delete(id);
        return BaseResponse.success("Xóa danh mục thành công");
    }

    @PutMapping("/{id}")
    public BaseResponse update(@PathVariable String id,
            @RequestBody @Valid vn.ezisolutions.cloud.product_service.dto.base.requests.ProjectCategoryUpdateRequest request) {
        return BaseResponse.success(service.update(id, request));
    }


    @PostMapping("/{id}/schema")
    public BaseResponse addSchema(@PathVariable String id,
                                  @RequestBody @Valid vn.ezisolutions.cloud.product_service.dto.base.requests.ProjectCategorySchemaRequest request) {
        return BaseResponse.success(service.addSchema(id, request));
    }

    @GetMapping("/{id}/schema")
    public BaseResponse getSchema(@PathVariable String id,
                                  @ModelAttribute vn.ezisolutions.cloud.product_service.dto.base.requests.PaginationRequest paginationRequest) {
        return BaseResponse.success(service.getSchema(id, paginationRequest));
    }

    @DeleteMapping("/{id}/schema/{fieldKey}")
    public BaseResponse removeSchema(@PathVariable String id, @PathVariable String fieldKey) {
        service.removeSchema(id, fieldKey);
        return BaseResponse.success("Xóa thuộc tính thành công");
    }

    @GetMapping("/{id}/schema/search")
    public BaseResponse searchSchema(@PathVariable String id,
                                     @ModelAttribute vn.ezisolutions.cloud.product_service.dto.base.requests.PaginationRequest paginationRequest) {
        return BaseResponse.success(service.searchSchema(id, paginationRequest));
    }

    @PutMapping("/{id}/schema/{fieldKey}")
    public BaseResponse updateSchema(@PathVariable String id, @PathVariable String fieldKey,
                                     @RequestBody @Valid vn.ezisolutions.cloud.product_service.dto.base.requests.ProjectCategorySchemaRequest request) {
        return BaseResponse.success(service.updateSchema(id, fieldKey, request));
    }
}