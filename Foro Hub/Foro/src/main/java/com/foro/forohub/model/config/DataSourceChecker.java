package com.foro.forohub.model.config;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;

@JsonIgnoreProperties(ignoreUnknown = true)
@Component
public class DataSourceChecker {

    @Autowired
    private DataSource dataSource;

    @PostConstruct
    public void testConexion() {
        System.out.println("🔍 Probando conexión a la base de datos...");
        try (Connection conn = dataSource.getConnection()) {
            System.out.println("✅ Conexión exitosa: " + conn.getMetaData().getURL());
            System.out.println("🧠 Base de datos: " + conn.getMetaData().getDatabaseProductName());
        } catch (Exception e) {
            System.err.println("❌ Error al conectar a la base de datos: " + e.getMessage());
        }
    }

    public class TestEmoji {
        public static void main(String[] args) {
            System.out.println("✅ Esto es una prueba");
            System.out.println("🧠 Esto es otra prueba");
        }
    }
}