package edu.cibertec.aspects;

import org.aspectj.lang.JoinPoint;

public class AuditoriaSonidoAspect {
    public void antesDeEmitir(JoinPoint jp) {
        System.out.println("[AOP-BEFORE] Clase: " + jp.getSignature().getDeclaringTypeName().split("\\.")[3] + ", Método: " + jp.getSignature().getName());
    }
    public void despuesDeEmitir(Object ret) {
        System.out.println("[AOP-AFTER] Sonido retornado: " + ret);
    }
    public void errorAlEmitir(Exception ex) {
        System.out.println("[AOP-ERROR] " + ex.getMessage());
    }
}
