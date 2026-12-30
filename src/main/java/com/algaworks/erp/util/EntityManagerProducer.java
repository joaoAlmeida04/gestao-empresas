package com.algaworks.erp.util;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.context.RequestScoped;
import javax.enterprise.inject.Disposes;
import javax.enterprise.inject.Produces;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

@ApplicationScoped
public class EntityManagerProducer {

    private EntityManagerFactory factory;

    @PostConstruct
    public void iniciar() {
        this.factory = Persistence.createEntityManagerFactory("AlgaWorksPU", configuracaoDoAmbiente());

        new CargaInicial(factory).executar();
    }

    @PreDestroy
    public void encerrar() {
        if (factory != null) {
            factory.close();
        }
    }

    @Produces
    @RequestScoped
    public EntityManager createEntityManager() {
        return this.factory.createEntityManager();
    }

    public void closeEntityManager(@Disposes EntityManager manager) {
        manager.close();
    }

    // As credenciais ficam fora do código: são lidas das variáveis de ambiente
    private Map<String, String> configuracaoDoAmbiente() {
        Map<String, String> propriedades = new HashMap<>();
        propriedades.put("javax.persistence.jdbc.user", obrigatoria("DB_USER"));
        propriedades.put("javax.persistence.jdbc.password", obrigatoria("DB_PASSWORD"));

        // opcional: sem ela vale a URL do persistence.xml
        String url = System.getenv("DB_URL");
        if (url != null && !url.isEmpty()) {
            propriedades.put("javax.persistence.jdbc.url", url);
        }

        return propriedades;
    }

    private String obrigatoria(String nome) {
        String valor = System.getenv(nome);
        if (valor == null) {
            throw new IllegalStateException("Defina a variável de ambiente " + nome + " (veja o README)");
        }
        return valor;
    }
}
