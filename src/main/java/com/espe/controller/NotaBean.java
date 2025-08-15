package com.espe.controller;

import com.espe.dao.NotaDAO;
import com.espe.model.Nota;
import com.espe.model.Usuario;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.faces.application.FacesMessage;
import java.io.Serializable;
import java.util.List;

@Named
@SessionScoped
public class NotaBean implements Serializable {

    private Nota nota = new Nota();
    private List<Nota> listaNotas;
    private NotaDAO notaDAO = new NotaDAO();

    // Getter y setter
    public Nota getNota() { return nota; }
    public void setNota(Nota nota) { this.nota = nota; }

    // Obtener notas del usuario logueado
    public List<Nota> getListaNotas() {
        Usuario usuario = getUsuarioSesion();
        if (usuario != null) {
            listaNotas = notaDAO.listarPorUsuario(usuario);
        }
        return listaNotas;
    }

    // Preparar nueva nota
    public String prepararNuevo() {
        nota = new Nota();
        return "nuevaNota.xhtml?faces-redirect=true";
    }

    // Guardar nota asociada al usuario logueado
    public String guardar() {
        Usuario usuario = getUsuarioSesion();
        if (usuario == null) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR,
                            "No hay usuario en sesión. Debes iniciar sesión primero.", ""));
            return null;
        }
        nota.setUsuario(usuario);
        notaDAO.guardar(nota);
        nota = new Nota();
        listaNotas = null; // forzar recarga
        return "index.xhtml?faces-redirect=true";
    }

    // Preparar edición de nota
    public String prepararEditar(Long id) {
        nota = notaDAO.buscarPorId(id);
        return "editarNota.xhtml?faces-redirect=true";
    }

    // Actualizar nota
    public String actualizar() {
        notaDAO.actualizar(nota);
        nota = new Nota();
        listaNotas = null;
        return "index.xhtml?faces-redirect=true";
    }

    // Eliminar nota
    public void eliminar(Long id) {
        notaDAO.eliminar(id);
        listaNotas = null; // forzar recarga
    }

    // Obtener usuario logueado desde sesión
    private Usuario getUsuarioSesion() {
        return (Usuario) FacesContext.getCurrentInstance()
                .getExternalContext()
                .getSessionMap()
                .get("usuarioLogueado");
    }
}
