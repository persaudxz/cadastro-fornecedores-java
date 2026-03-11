package dao;

import model.Socio;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class SocioDAO {

    public void salvar(Socio socio, String cnpjEmpresa) {

        String sql = "INSERT INTO socios (nome_socio, cpf_cnpj, qualificacao, empresa_cnpj) VALUES (?,?,?,?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, socio.getNome_socio());
            stmt.setString(2, socio.getCnpj_cpf_do_socio());
            stmt.setString(3, socio.getQualificacao_socio());
            stmt.setString(4, cnpjEmpresa);

            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}