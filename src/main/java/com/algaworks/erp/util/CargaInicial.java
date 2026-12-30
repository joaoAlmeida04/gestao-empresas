package com.algaworks.erp.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;

/**
 * Insere os ramos de atividade e as empresas de exemplo quando o banco está vazio.
 * Se já existir algum ramo cadastrado, não faz nada.
 */
class CargaInicial {

    private static final String SCRIPT = "/META-INF/sql/dados-iniciais.sql";

    private final EntityManagerFactory factory;

    CargaInicial(EntityManagerFactory factory) {
        this.factory = factory;
    }

    void executar() {
        EntityManager manager = factory.createEntityManager();

        try {
            Long ramos = manager.createQuery("select count(r) from RamoAtividade r", Long.class).getSingleResult();
            if (ramos > 0) {
                return;
            }

            manager.getTransaction().begin();
            for (String comando : lerComandos()) {
                manager.createNativeQuery(comando).executeUpdate();
            }
            manager.getTransaction().commit();
        } finally {
            if (manager.getTransaction().isActive()) {
                manager.getTransaction().rollback();
            }
            manager.close();
        }
    }

    // O script tem um comando por linha. UTF-8 explícito para os acentos não dependerem do sistema operacional
    private List<String> lerComandos() {
        try (BufferedReader leitor = new BufferedReader(
                new InputStreamReader(getClass().getResourceAsStream(SCRIPT), StandardCharsets.UTF_8))) {
            return leitor.lines().map(String::trim).filter(linha -> !linha.isEmpty()).collect(Collectors.toList());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
