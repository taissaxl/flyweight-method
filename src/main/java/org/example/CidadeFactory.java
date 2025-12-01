package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CidadeFactory {
    private static Map<String, Cidade> cidades = new HashMap<>();

    public static Cidade getCidade(String nome, String uf) {
        Cidade cidade = cidades.get(nome);
        if (cidade == null) {
            cidade = new Cidade(nome, uf);
            cidades.put(nome, cidade);
        }
        return cidade;
    }

    public static int getTotalCidades() {
        return cidades.size();
    }

    public static class Petshop {

        private List<Cliente> clientes = new ArrayList<>();

        public void cadastrarCliente(String nomeCliente, String nomeCidade, String uf) {
            Cidade cidade = getCidade(nomeCidade, uf);
            Cliente cliente = new Cliente(nomeCliente, cidade);
            clientes.add(cliente);
        }

        public List<String> obterClientes() {
            List<String> saida = new ArrayList<String>();
            for (Cliente cliente : this.clientes) {
                saida.add(cliente.obterCliente());
            }
            return saida;
        }

    }
}