package com.tkm.SistemaSegurosApplication.Dao.Repository;


// <editor-fold desc="Importações necessárias para trabalhar com banco de dados e arquivos de propriedades">
/*
  1. Representa a conexão com o banco de dados
  2. Classe que gerencia conexões JDBC
  3. Exceção lançada em erros de SQL
  4. Para ler arquivos de propriedades (configurações)
  5. Para ler o arquivo de configuração como fluxo de entrada
*/
// </editor-fold>
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.InputStream;

public class ConnectionFactory {


    // <editor-fold desc="Método estático para obter uma conexão com o banco de dados">
/*

*/
// </editor-fold>
    public static Connection getConnection() throws SQLException {


        // <editor-fold desc="Tenta abrir um fluxo de leitura do arquivo db.properties que está no classpath">
        /*...*/
        // </editor-fold>
        try (InputStream input = ConnectionFactory.class.getClassLoader().getResourceAsStream("db.properties")) {

            // <editor-fold desc="Cria um objeto Properties para carregar as configurações do arquivo">
            // </editor-fold>
            Properties props = new Properties();
            // <editor-fold desc="Lê o conteúdo do arquivo e carrega nas propriedades">
            // </editor-fold>
            props.load(input);


            // <editor-fold desc="Lê as propriedades específicas do banco de dados">

// </editor-fold>
            String url = props.getProperty("db.url");
            String user = props.getProperty("db.user");
            String password = props.getProperty("db.password");


            // <editor-fold desc="Retorna uma conexão JDBC usando o DriverManager com as informações lidas">
            // </editor-fold>
            return DriverManager.getConnection(url, user, password);

        } catch (Exception e) {

            // <editor-fold desc="Caso ocorra qualquer erro (arquivo não encontrado, erro de leitura, etc),">

            // </editor-fold>
            // <editor-fold desc="lança uma SQLException encapsulando o erro original">

            // </editor-fold>
            throw new SQLException("Erro ao conectar ao banco de dados: " + e.getMessage(), e);
        }
    }
}
