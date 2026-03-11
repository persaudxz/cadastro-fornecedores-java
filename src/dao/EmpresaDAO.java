package dao;

import model.Empresa;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class EmpresaDAO {

    public void salvar(Empresa empresa) {

        String sql = "INSERT INTO empresas (cnpj, razao_social, nome_fantasia, logradouro) VALUES (?,?,?,?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, empresa.getCnpj());
            stmt.setString(2, empresa.getRazao_social());
            stmt.setString(3, empresa.getNome_fantasia());
            stmt.setString(4, empresa.getLogradouro());

            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}