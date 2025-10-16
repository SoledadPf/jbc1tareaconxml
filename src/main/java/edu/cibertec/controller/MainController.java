package edu.cibertec.controller;

import edu.cibertec.service.AnimalService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainController {
    public static void main(String[] args) {
        System.out.println("== Tarea: Spring Core (XML) - Valery Massiel Poma Flores ==");
        ApplicationContext ctx = new ClassPathXmlApplicationContext("AppConfig.xml");

        AnimalService service = ctx.getBean("animalService", AnimalService.class);

        service.alimentar();
        System.out.println("---");
        service.hacerSonido();

        ((ClassPathXmlApplicationContext) ctx).close();
    }
}
