package com.biblioteca.config;

import org.apache.cxf.binding.soap.SoapMessage;
import org.apache.cxf.binding.soap.interceptor.AbstractSoapInterceptor;
import org.apache.cxf.interceptor.Fault;
import org.apache.cxf.phase.Phase;
import org.springframework.stereotype.Component;

/**
 * Configuración de seguridad WS-Security para servicios SOAP.
 * 
 * <p>Esta clase implementa interceptores para agregar seguridad
 * a los servicios SOAP usando WS-Security.
 * 
 * @author Sistema Biblioteca
 * @version 1.0.0
 */
@Component
public class SoapSecurityConfig extends AbstractSoapInterceptor {

    public SoapSecurityConfig() {
        super(Phase.PRE_PROTOCOL);
    }

    @Override
    public void handleMessage(SoapMessage message) throws Fault {
        // Aquí se puede implementar la validación de WS-Security
        // Por ejemplo, validar tokens, usuarios, etc.
        // Por ahora, se permite el acceso (se puede configurar más adelante)
    }
}

