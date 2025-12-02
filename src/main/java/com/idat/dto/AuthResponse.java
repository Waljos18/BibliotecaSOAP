package com.idat.dto;

public class AuthResponse {
    private String token;
    private String email;
    private String tipoUsuario;
    private Integer codigo;
    private String mensaje;
    
    public AuthResponse() {
    }
    
    public AuthResponse(String token, String email, String tipoUsuario, Integer codigo) {
        this.token = token;
        this.email = email;
        this.tipoUsuario = tipoUsuario;
        this.codigo = codigo;
    }
    
    public AuthResponse(String mensaje) {
        this.mensaje = mensaje;
    }
    
    public String getToken() {
        return token;
    }
    
    public void setToken(String token) {
        this.token = token;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getTipoUsuario() {
        return tipoUsuario;
    }
    
    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }
    
    public Integer getCodigo() {
        return codigo;
    }
    
    public void setCodigo(Integer codigo) {
        this.codigo = codigo;
    }
    
    public String getMensaje() {
        return mensaje;
    }
    
    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}

