package vn.ezisolutions.cloud.product_service.controllers.base;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import vn.ezisolutions.cloud.product_service.core.AuthorizedUser;
import vn.ezisolutions.cloud.product_service.core.BaseResponse;
import vn.ezisolutions.cloud.product_service.dto.base.requests.ProjectCreateRequest;
import vn.ezisolutions.cloud.product_service.dto.base.responses.ProjectCreateResponse;
import vn.ezisolutions.cloud.product_service.services.product.ProjectService;

@RestController
@RequestMapping("/base/projects")
public class ProjectController {

    @Autowired
    private ProjectService service;

    @GetMapping("/category/{categoryId}")
    public BaseResponse getByCategory(@PathVariable String categoryId, @PageableDefault(size = 10) Pageable pageable) {
        return BaseResponse.success(service.getProjectsByCategory(categoryId, pageable));
    }

    @PostMapping("")
    public BaseResponse create(@AuthenticationPrincipal AuthorizedUser authorizedUser,
            @Valid @RequestBody ProjectCreateRequest request) {
        request.setOwner(authorizedUser);
        try {
            ProjectCreateResponse response = service.save(request);
            return BaseResponse.success(response);
        } catch (Exception e) {
            return BaseResponse.fail(e.getMessage());
        }

    }
}
