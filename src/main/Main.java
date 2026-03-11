package main;

import client.BrasilApiClient;
import com.google.gson.Gson;
import dao.EmpresaDAO;
import dao.SocioDAO;
import model.Empresa;
import model.Socio;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o CNPJ:");

        String cnpj = scanner.nextLine();

        cnpj = cnpj.replaceAll("[^0-9]", "");

        try {

            BrasilApiClient api = new BrasilApiClient();

            String json = api.buscarEmpresa(cnpj);

            Gson gson = new Gson();

            Empresa empresa = gson.fromJson(json, Empresa.class);

            System.out.println("Razão Social: " + empresa.getRazao_social());
            System.out.println("Nome Fantasia: " + empresa.getNome_fantasia());
            System.out.println("CNPJ: " + empresa.getCnpj());
            System.out.println("Endereço: " + empresa.getLogradouro());

            EmpresaDAO empresaDAO = new EmpresaDAO();
            empresaDAO.salvar(empresa);

            SocioDAO socioDAO = new SocioDAO();

            if (empresa.getQsa() != null) {
                for (Socio socio : empresa.getQsa()) {
                    socioDAO.salvar(socio, empresa.getCnpj());
                }
            }

            System.out.println("Empresa cadastrada com sucesso!");

        } catch (Exception e) {

            System.out.println("Erro: " + e.getMessage());

        }
    }
}