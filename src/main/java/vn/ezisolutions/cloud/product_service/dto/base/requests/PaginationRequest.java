package vn.ezisolutions.cloud.product_service.dto.base.requests;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaginationRequest {
    private int page = 1;
    private int limit = 10;
    private String keyword;
    private String sortField = "createdAt";
    private String sortDirection = "DESC";

    public Pageable getPageable() {
        Sort sort = Sort.by(Sort.Direction.fromString(sortDirection), sortField);
        return PageRequest.of(page - 1, limit, sort);
    }
}
