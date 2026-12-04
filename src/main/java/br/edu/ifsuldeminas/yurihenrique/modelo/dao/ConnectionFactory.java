package br.edu.ifsuldeminas.yurihenrique.modelo.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Fábrica de conexões JDBC centralizada.
 *
 * Credenciais por variáveis de ambiente (recomendado em nuvem) ou propriedades
 * de sistema (-D...); fallback = configuração local original. NA VERSÃO PUBLICADA
 * NÃO use localhost: defina DB_URL apontando para o servidor MySQL remoto.
 *
 *   DB_URL, DB_USER, DB_PASSWORD, DB_DRIVER (padrão com.mysql.cj.jdbc.Driver)
 */
public class ConnectionFactory {

    // Fallback local original (desenvolvimento).
    private static final String DEFAULT_LOCAL_URL =
            "jdbc:mysql://localhost:3307/supermercado_isa_yuri?useSSL=false&allowPublicKeyRetrieval=true&useUnicode=true&characterEncoding=UTF-8&serverTimezone=America/Sao_Paulo";
    private static final String DEFAULT_LOCAL_USER = "root";
    private static final String DEFAULT_LOCAL_PASSWORD = "1234";

    private static final String DB_URL = env("DB_URL", DEFAULT_LOCAL_URL);
    private static final String DB_DRIVER = env("DB_DRIVER", "com.mysql.cj.jdbc.Driver");
    private static final String DB_USER = env("DB_USER", DEFAULT_LOCAL_USER);
    private static final String DB_PASSWORD = env("DB_PASSWORD", DEFAULT_LOCAL_PASSWORD);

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
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    public PreparedStatement getPreparedStatement(String sql) throws SQLException {
        Connection con = getConnection();
        return con.prepareStatement(sql, PreparedStatement.NO_GENERATED_KEYS);
    }

    private static String env(String name, String defaultValue) {
        String value = System.getenv(name);
        if (value == null) {
            value = System.getProperty(name);
        }
        return value != null ? value : defaultValue;
    }
}
