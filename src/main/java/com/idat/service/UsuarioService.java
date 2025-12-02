package com.idat.service;

import com.idat.model.Usuario;
import java.util.List;

public interface UsuarioService {
    Usuario buscarUsuario(Integer codigo);
    Usuario buscarPorEmail(String email);
    boolean registrarUsuario(Usuario usuario);
    List<Usuario> listarUsuarios();
    boolean validarCredenciales(String email, String password);
}

