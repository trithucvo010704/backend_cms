package vn.ezisolutions.cloud.product_service.controllers.base;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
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

    @PostMapping("")
    public BaseResponse create(@AuthenticationPrincipal AuthorizedUser authorizedUser, @Valid @RequestBody ProjectCreateRequest request) {
        request.setOwner(authorizedUser);
        try {
            ProjectCreateResponse response = service.save(request);
            return BaseResponse.success(response);
        } catch (Exception e) {
            return BaseResponse.fail(e.getMessage());
        }

    }
}
