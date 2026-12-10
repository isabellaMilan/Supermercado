package br.edu.ifsuldeminas.yurihenrique.modelo.dao;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ConnectionFactory {
    private static final String DB_DRIVER = "org.postgresql.Driver";
    private static final DbConfig DB_CONFIG = resolveConfig();

    private static ConnectionFactory instance;

    private ConnectionFactory() {
        try {
            Class.forName(DB_DRIVER);
        } catch (ClassNotFoundException ex) {
            throw new RuntimeException("Driver do banco de dados não encontrado.", ex);
        }
    }

    public static ConnectionFactory getInstance() {
        if (instance == null) {
            instance = new ConnectionFactory();
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {
        if (DB_CONFIG.user == null || DB_CONFIG.user.isBlank()) {
            return DriverManager.getConnection(DB_CONFIG.url);
        }
        return DriverManager.getConnection(DB_CONFIG.url, DB_CONFIG.user, DB_CONFIG.password);
    }

    public PreparedStatement getPreparedStatement(String sql) throws SQLException {
        Connection con = getConnection();
        return con.prepareStatement(sql, PreparedStatement.NO_GENERATED_KEYS);
    }

    private static DbConfig resolveConfig() {
        // 1) JDBC explícito (recomendado quando você define manualmente)
        String jdbcUrl = env("DB_URL");
        if (jdbcUrl == null) {
            jdbcUrl = env("JDBC_DATABASE_URL");
        }
        if (jdbcUrl != null) {
            return new DbConfig(jdbcUrl, env("DB_USER"), env("DB_PASSWORD"));
        }

        // 2) URL no formato postgres://user:pass@host:port/db (padrão do Render)
        String databaseUrl = env("DATABASE_URL");
        if (databaseUrl != null) {
            return fromDatabaseUrl(databaseUrl);
        }

        // 3) Fallback local
        return new DbConfig(
                "jdbc:postgresql://localhost:5432/supermercado_isa_yuri",
                envOrDefault("DB_USER", "postgres"),
                envOrDefault("DB_PASSWORD", "postgres"));
    }

    private static DbConfig fromDatabaseUrl(String databaseUrl) {
        String value = databaseUrl.trim();
        // Aceita postgres:// ou postgresql://
        if (value.startsWith("postgres://")) {
            value = "postgresql://" + value.substring("postgres://".length());
        }
        if (!value.startsWith("postgresql://")) {
            throw new RuntimeException("DATABASE_URL inválida: esperado formato postgres://...");
        }

        URI uri = URI.create(value);
        String host = uri.getHost();
        int port = uri.getPort() == -1 ? 5432 : uri.getPort();
        String path = uri.getPath(); // /dbname
        String dbName = (path == null || path.isBlank()) ? "" : path;

        String query = uri.getQuery();
        String jdbcUrl = "jdbc:postgresql://" + host + ":" + port + dbName + (query != null && !query.isBlank() ? "?" + query : "");

        String user = null;
        String password = null;
        String userInfo = uri.getUserInfo();
        if (userInfo != null && !userInfo.isBlank()) {
            int sep = userInfo.indexOf(':');
            if (sep >= 0) {
                user = decode(userInfo.substring(0, sep));
                password = decode(userInfo.substring(sep + 1));
            } else {
                user = decode(userInfo);
            }
        }

        // Permite sobrescrever por env vars, se definidas
        String envUser = env("DB_USER");
        String envPassword = env("DB_PASSWORD");
        if (envUser != null) {
            user = envUser;
        }
        if (envPassword != null) {
            password = envPassword;
        }

        return new DbConfig(jdbcUrl, user, password);
    }

    private static String decode(String value) {
        return URLDecoder.decode(value, StandardCharsets.UTF_8);
    }

    private static String env(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            return null;
        }
        return value.trim();
    }

    private static String envOrDefault(String name, String fallback) {
        String value = env(name);
        return value == null ? fallback : value;
    }

    private static final class DbConfig {
        final String url;
        final String user;
        final String password;

        DbConfig(String url, String user, String password) {
            this.url = url;
            this.user = user;
            this.password = password;
        }
    }
}

