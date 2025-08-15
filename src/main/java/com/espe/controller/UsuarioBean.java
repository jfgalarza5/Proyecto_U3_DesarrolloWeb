package com.espe.controller;

import com.espe.dao.UsuarioDAO;
import com.espe.model.Usuario;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import java.io.Serializable;
import java.io.IOException;
import java.util.List;

@Named
@SessionScoped
public class UsuarioBean implements Serializable {

    private Usuario usuario = new Usuario();
    private List<Usuario> listaUsuarios;
    private UsuarioDAO dao = new UsuarioDAO();

    // Obtener lista de usuarios
    public List<Usuario> getListaUsuarios() {
        if (listaUsuarios == null) {
            listaUsuarios = dao.listar();
        }
        return listaUsuarios;
    }

    // Getter y setter del usuario
    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    // Guardar nuevo usuario y loguearlo automáticamente
    public void guardar() {
        dao.guardar(usuario);
        listaUsuarios = dao.listar();

        // Guardar usuario en sesión
        FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put("usuarioLogueado", usuario);

        // Redirigir a listarNotas.xhtml
        try {
            FacesContext.getCurrentInstance().getExternalContext().redirect("index.xhtml");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Limpiar objeto usuario
        usuario = new Usuario();
    }

    // Preparar edición
    public String prepararEditar(String username) {
        usuario = dao.buscarPorUsername(username);
        return "editarNota.xhtml?faces-redirect=true";
    }

    // Actualizar usuario
    public String actualizar() {
        dao.actualizar(usuario);
        listaUsuarios = dao.listar();
        usuario = new Usuario();
        return "index.xhtml?faces-redirect=true";
    }

    // Eliminar usuario
    public void eliminar(String username) {
        dao.eliminar(username);
        listaUsuarios = dao.listar();
    }

    // Preparar nuevo usuario
    public String prepararNuevo() {
        usuario = new Usuario();
        return "nuevaNota.xhtml?faces-redirect=true";
    }
}
