package vn.ezisolutions.cloud.product_service.core;

import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collection;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class AuthorizedUser {

    protected Integer id;
    protected String username;
    protected List<String> roles;
    protected String name;

    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (roles != null && !roles.isEmpty()) {
            return roles.stream().map(SimpleGrantedAuthority::new).toList();
        }
        return null;
    }

}
