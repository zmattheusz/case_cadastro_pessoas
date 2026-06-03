package com.iam.cadastro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
 * @SpringBootApplication é um atalho para três anotações:
 *   @Configuration      → esta classe pode declarar beans (objetos gerenciados pelo Spring)
 *   @EnableAutoConfiguration → Spring configura automaticamente o que encontrar no classpath
 *   @ComponentScan      → varre o pacote "com.iam.cadastro" por @Service, @Controller, etc.
 */
@SpringBootApplication
public class CadastroApplication {

    public static void main(String[] args) {
        SpringApplication.run(CadastroApplication.class, args);
    }
}
