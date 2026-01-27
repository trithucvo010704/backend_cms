package vn.ezisolutions.cloud.product_service.configs;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import vn.ezisolutions.cloud.product_service.core.AuthorizedUser;
import vn.ezisolutions.cloud.product_service.services.shared.IdSystemCacheService;

import java.io.IOException;

@Component
public class ApiTokenFilter extends OncePerRequestFilter {
    private static final Logger logger = LoggerFactory.getLogger(ApiTokenFilter.class);

    @Autowired
    private IdSystemCacheService idSystemCacheService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String jwt = request.getHeader("Authorization");
        if (jwt == null || !isValidToken(jwt)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Unauthenticated");
            return;
        }

        filterChain.doFilter(request, response);
    }

    private boolean isValidToken(String token) {
        if (!token.startsWith("Bearer ")) {
            return false;
        }
        token = token.replaceFirst("Bearer ", "");
        try {
            AuthorizedUser user = idSystemCacheService.getUser(token);
            if (user == null) {
                throw new Exception(String.format("Token %s not found", token));
            }
            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(authentication);
            logger.info(user.toString());
            return true;
        } catch (Exception e) {
            logger.error(e.getMessage());
            return false;
        }
    }
}
