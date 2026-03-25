package cr.ac.una.proyecto_programacion_iv_bolsa_empleo.config;

import cr.ac.una.proyecto_programacion_iv_bolsa_empleo.models.*;
import cr.ac.una.proyecto_programacion_iv_bolsa_empleo.services.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.LocalDate;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner cargarDatos(
            AdminService adminService,
            EmpresaService empresaService,
            OferenteService oferenteService,
            CaracteristicaService caracteristicaService,
            HabilidadService habilidadService,
            PuestoService puestoService,
            RequisitoPuestoService requisitoPuestoService) {

        return args -> {
            if (!empresaService.obtenerTodas().isEmpty()) return;

            Administrador admin = new Administrador();
            admin.setIdentificacion("admin01");
            admin.setNombre("Administrador");
            admin.setClave("admin123");
            adminService.guardar(admin);


            // Lenguajes de programacion
            Caracteristica lenguajes  = car(caracteristicaService, "Lenguajes de Programacion", null);
            Caracteristica java       = car(caracteristicaService, "Java",        lenguajes);
            Caracteristica python     = car(caracteristicaService, "Python",      lenguajes);
            Caracteristica csharp     = car(caracteristicaService, "C#",          lenguajes);

            // Tecnologias Web
            Caracteristica techWeb    = car(caracteristicaService, "Tecnologias Web", null);
            Caracteristica html       = car(caracteristicaService, "HTML",        techWeb);
            Caracteristica css        = car(caracteristicaService, "CSS",         techWeb);
            Caracteristica react      = car(caracteristicaService, "React",       techWeb);
            Caracteristica spring     = car(caracteristicaService, "Spring Boot", techWeb);

            // Bases de datos
            Caracteristica baseDatos  = car(caracteristicaService, "Bases de Datos", null);
            Caracteristica mysql      = car(caracteristicaService, "MySQL",       baseDatos);
            Caracteristica postgres   = car(caracteristicaService, "PostgreSQL",  baseDatos);

            // Testing
            Caracteristica testing    = car(caracteristicaService, "Testing", null);
            Caracteristica junit      = car(caracteristicaService, "JUnit",       testing);
            Caracteristica selenium   = car(caracteristicaService, "Selenium",    testing);

            // EMPRESAS

            // Aprobadas (pueden iniciar sesion)
            Empresa softLab = empresa(empresaService,
                    "SoftLab CR", "San Jose",
                    "rrhh@softlab.cr", "8888-1111",
                    "Empresa de desarrollo de software a medida.", true);

            Empresa webSoft = empresa(empresaService,
                    "WebSoft Solutions", "Heredia",
                    "contacto@websoft.com", "8888-2222",
                    "Agencia especializada en desarrollo web.", true);

            Empresa secureTech = empresa(empresaService,
                    "SecureTech SA", "Cartago",
                    "hr@securetech.cr", "8888-3333",
                    "Consultora de ciberseguridad y auditoria.", true);

            // Pendiente (para probar flujo de aprobacion desde admin)
            empresa(empresaService,
                    "StartupNova", "Alajuela",
                    "info@startupnova.cr", "8888-4444",
                    "Startup de inteligencia artificial.", false);

            // OFERENTES

            // Aprobados (pueden iniciar sesion)
            Oferente jose = oferente(oferenteService,
                    "1-0101-0101", "Jose", "Sanchez",
                    "Costarricense", "8700-1111",
                    "jose.sanchez@gmail.com", "San Jose", true);

            Oferente maria = oferente(oferenteService,
                    "1-0202-0202", "Maria", "Gonzalez",
                    "Costarricense", "8700-2222",
                    "maria.gonzalez@gmail.com", "Heredia", true);

            Oferente carlos = oferente(oferenteService,
                    "1-0303-0303", "Carlos", "Vargas",
                    "Costarricense", "8700-3333",
                    "carlos.vargas@gmail.com", "Cartago", true);

            // Pendiente (para probar flujo de aprobacion desde admin)
            oferente(oferenteService,
                    "1-0404-0404", "Sofia", "Rojas",
                    "Costarricense", "8700-4444",
                    "sofia.rojas@gmail.com", "Limon", false);

            // HABILIDADES

            // Jose: Full Stack Java — coincide bien con puestos de SoftLab
            habilidad(habilidadService, jose, java,     5);
            habilidad(habilidadService, jose, spring,   4);
            habilidad(habilidadService, jose, mysql,    4);
            habilidad(habilidadService, jose, html,     3);
            habilidad(habilidadService, jose, junit,    3);

            // Maria: Frontend — coincide con puestos de WebSoft
            habilidad(habilidadService, maria, html,    5);
            habilidad(habilidadService, maria, css,     5);
            habilidad(habilidadService, maria, react,   4);
            habilidad(habilidadService, maria, selenium,3);

            // Carlos: Backend Python + BD — coincidencia parcial en varios puestos
            habilidad(habilidadService, carlos, python,   5);
            habilidad(habilidadService, carlos, mysql,    5);
            habilidad(habilidadService, carlos, postgres, 4);
            habilidad(habilidadService, carlos, java,     2);
            habilidad(habilidadService, carlos, junit,    2);

            // PUESTOS Y REQUISITOS

            // SoftLab — Full Stack Developer (publico, activo)
            Puesto p1 = puesto(puestoService, softLab,
                    "Full Stack Developer", 1800000.0,
                    true, true, LocalDate.now().minusDays(2));
            req(requisitoPuestoService, p1, java,   4);
            req(requisitoPuestoService, p1, spring, 3);
            req(requisitoPuestoService, p1, mysql,  3);
            req(requisitoPuestoService, p1, html,   2);

            // SoftLab — Backend Java Junior (publico, activo)
            Puesto p2 = puesto(puestoService, softLab,
                    "Backend Java Junior", 900000.0,
                    true, true, LocalDate.now().minusDays(5));
            req(requisitoPuestoService, p2, java,  2);
            req(requisitoPuestoService, p2, mysql, 2);

            // SoftLab — QA Analyst (privado, activo)
            Puesto p3 = puesto(puestoService, softLab,
                    "QA Analyst", 1100000.0,
                    false, true, LocalDate.now().minusDays(8));
            req(requisitoPuestoService, p3, junit,    3);
            req(requisitoPuestoService, p3, selenium, 3);

            // WebSoft — Frontend Developer (publico, activo)
            Puesto p4 = puesto(puestoService, webSoft,
                    "Frontend Developer", 1300000.0,
                    true, true, LocalDate.now().minusDays(1));
            req(requisitoPuestoService, p4, react, 3);
            req(requisitoPuestoService, p4, html,  3);
            req(requisitoPuestoService, p4, css,   3);

            // WebSoft — Desarrollador Spring Thymeleaf (publico, activo)
            Puesto p5 = puesto(puestoService, webSoft,
                    "Desarrollador Spring + Thymeleaf", 1200000.0,
                    true, true, LocalDate.now().minusDays(3));
            req(requisitoPuestoService, p5, spring, 3);
            req(requisitoPuestoService, p5, mysql,  2);

            // WebSoft — puesto desactivado (para probar badge inactivo)
            Puesto p6 = puesto(puestoService, webSoft,
                    "Mobile Developer", 1000000.0,
                    true, false, LocalDate.now().minusDays(20));
            req(requisitoPuestoService, p6, csharp, 3);

            // SecureTech — Backend Python (publico, activo)
            Puesto p7 = puesto(puestoService, secureTech,
                    "Backend Python Developer", 1500000.0,
                    true, true, LocalDate.now().minusDays(4));
            req(requisitoPuestoService, p7, python,   4);
            req(requisitoPuestoService, p7, postgres, 3);
            req(requisitoPuestoService, p7, junit,    2);

            // SecureTech — DBA (privado, activo)
            Puesto p8 = puesto(puestoService, secureTech,
                    "Administrador de Base de Datos", 1600000.0,
                    false, true, LocalDate.now().minusDays(6));
            req(requisitoPuestoService, p8, mysql,    4);
            req(requisitoPuestoService, p8, postgres, 4);

            System.out.println(">>> [DataLoader] Datos iniciales cargados correctamente.");
        };
    }

    // METODOS AUXILIARES

    private Caracteristica car(CaracteristicaService s, String nombre, Caracteristica padre) {
        Caracteristica c = new Caracteristica();
        c.setNombre(nombre);
        c.setPadre(padre);
        return s.guardar(c);
    }

    private Empresa empresa(EmpresaService s, String nombre, String loc,
                            String correo, String tel, String desc, boolean aprobado) {
        Empresa e = new Empresa();
        e.setNombre(nombre);
        e.setLocalizacion(loc);
        e.setCorreo(correo);
        e.setTelefono(tel);
        e.setDescripcion(desc);
        e.setPassword(correo);
        e.setAprobado(aprobado);
        return s.guardar(e);
    }

    private Oferente oferente(OferenteService s, String id, String nombre,
                              String apellido, String nac, String tel,
                              String correo, String residencia, boolean aprobado) {
        Oferente o = new Oferente();
        o.setIdentificacion(id);
        o.setNombre(nombre);
        o.setPrimerApellido(apellido);
        o.setNacionalidad(nac);
        o.setTelefono(tel);
        o.setCorreo(correo);
        o.setResidencia(residencia);
        o.setPassword(id);
        o.setAprobado(aprobado);
        return s.guardar(o);
    }

    private void habilidad(HabilidadService s, Oferente o, Caracteristica c, int nivel) {
        Habilidad h = new Habilidad();
        h.setOferente(o);
        h.setCaracteristica(c);
        h.setNivel(nivel);
        s.guardar(h);
    }

    private Puesto puesto(PuestoService s, Empresa e, String desc,
                          Double salario, boolean publico, boolean activo, LocalDate fecha) {
        Puesto p = new Puesto();
        p.setEmpresa(e);
        p.setDescripcion(desc);
        p.setSalario(salario);
        p.setPublica(publico);
        p.setActivo(activo);
        p.setFechaCreacion(fecha);
        return s.guardar(p);
    }

    private void req(RequisitoPuestoService s, Puesto p, Caracteristica c, int nivel) {
        RequisitoPuesto r = new RequisitoPuesto();
        r.setPuesto(p);
        r.setCaracteristica(c);
        r.setNivelDeseado(nivel);
        s.guardar(r);
    }
}