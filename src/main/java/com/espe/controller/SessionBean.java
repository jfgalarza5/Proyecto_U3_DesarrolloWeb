package com.espe.controller;

import com.espe.dao.UsuarioDAO;
import com.espe.model.Usuario;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import java.io.Serializable;
import java.io.IOException;
import jakarta.faces.application.NavigationHandler;

@Named
@SessionScoped
public class SessionBean implements Serializable {

    private String username;
    private String password;
    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    // Getters y setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    // Obtener usuario logueado desde la sesión
    public Usuario getUsuario() {
        return (Usuario) FacesContext.getCurrentInstance()
                .getExternalContext().getSessionMap().get("usuarioLogueado");
    }

    // Login
    public String login() {
        Usuario u = usuarioDAO.buscarPorUsername(username);

        if (u != null && u.getPassword().equals(password)) {
            // Guardar usuario en sesión
            FacesContext.getCurrentInstance().getExternalContext()
                    .getSessionMap().put("usuarioLogueado", u);
            return "index.xhtml?faces-redirect=true";
        } else {
            // Agregar mensaje de error global
            FacesContext.getCurrentInstance().addMessage(null,
                    new jakarta.faces.application.FacesMessage(
                            jakarta.faces.application.FacesMessage.SEVERITY_ERROR,
                            "Usuario o contraseña incorrectos",
                            null));

            return null; // No redirige, se queda en la misma página
        }
    }


    // Logout
    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "login.xhtml?faces-redirect=true";
    }

    // Verificar sesión antes de cargar páginas
    public void verificarSesion() {
        if (getUsuario() == null) {
            FacesContext context = FacesContext.getCurrentInstance();
            NavigationHandler nh = context.getApplication().getNavigationHandler();
            nh.handleNavigation(context, null, "login.xhtml?faces-redirect=true");
            context.renderResponse(); // Detener el ciclo actual de JSF
        }
    }
}
