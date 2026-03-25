package cr.ac.una.proyecto_programacion_iv_bolsa_empleo.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class NoCacheFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {

        HttpServletRequest  req  = (HttpServletRequest)  request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String uri = req.getRequestURI();

        // Solo aplica a rutas protegidas
        if (uri.startsWith("/empresa") ||
                uri.startsWith("/oferente") ||
                uri.startsWith("/admin")) {

            // Verificar que haya sesion activa
            HttpSession session = req.getSession(false);
            String rol = (session != null) ? (String) session.getAttribute("rol") : null;

            if (rol == null) {
                // No hay sesion: redirigir al login
                resp.sendRedirect(req.getContextPath() + "/login");
                return;
            }

            // Hay sesion: agregar headers para que el navegador no cachee
            resp.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
            resp.setHeader("Pragma", "no-cache");
            resp.setDateHeader("Expires", 0);
        }

        chain.doFilter(request, response);
    }
}