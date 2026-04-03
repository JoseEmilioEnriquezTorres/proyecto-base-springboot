package mx.edu.utez.aplicacion5e.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private JwtService jwtService;

    public JwtAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        // extraemos la cabecera de authorization de la peticion
        String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);

        // verificar que no venga null o sin el prefijo
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // extraer solo el codigo del token
        String jwt = authHeader.substring(7).trim();

        if (jwt.isEmpty() || !jwtService.isTokenValid(jwt)) {

            filterChain.doFilter(request, response);
            return;
        }

        String username = jwtService.extractUsername(jwt);

        if (username == null || username.isBlank()) {
            filterChain.doFilter(request, response);
            return;
        }


        List<SimpleGrantedAuthority> authorities =jwtService.extractRoleAuthorities(jwt).stream()
                .map(SimpleGrantedAuthority::new)
                        .toList();


        // crear los objetos necesarios para la session temporal
        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                username, null, authorities);
        authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
        SecurityContextHolder.getContext().setAuthentication(authToken);


        // continual con la cadena de filtros
        filterChain.doFilter(request, response);
    }
}
