package com.idat.service.impl;

import com.idat.dao.UsuarioDAO;
import com.idat.model.Usuario;
import com.idat.service.UsuarioService;
import java.sql.SQLException;
import java.util.List;

public class UsuarioServiceImpl implements UsuarioService {
    
    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    
    @Override
    public Usuario buscarUsuario(Integer codigo) {
        try {
            return usuarioDAO.buscarPorCodigo(codigo);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public Usuario buscarPorEmail(String email) {
        try {
            return usuarioDAO.buscarPorEmail(email);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public boolean registrarUsuario(Usuario usuario) {
        try {
            return usuarioDAO.registrarUsuario(usuario);
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public List<Usuario> listarUsuarios() {
        try {
            return usuarioDAO.listarTodos();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    @Override
    public boolean validarCredenciales(String email, String password) {
        try {
            Usuario usuario = usuarioDAO.buscarPorEmail(email);
            if (usuario != null && usuario.getPassword() != null) {
                return usuario.getPassword().equals(password) && 
                       "ACTIVO".equals(usuario.getEstado());
            }
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}

