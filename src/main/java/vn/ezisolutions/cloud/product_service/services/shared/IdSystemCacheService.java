package vn.ezisolutions.cloud.product_service.services.shared;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.stereotype.Service;
import vn.ezisolutions.cloud.product_service.core.AbstractCacheService;
import vn.ezisolutions.cloud.product_service.core.AuthorizedUser;
import vn.ezisolutions.cloud.product_service.core.RedisClient;

@Service
public class IdSystemCacheService extends AbstractCacheService {

    IdSystemCacheService(RedisClient client) {
        super(client, "id_system");
    }

    public AuthorizedUser getUser(String token) throws JsonProcessingException {
        return get("tokens", token, AuthorizedUser.class);
    }


}
