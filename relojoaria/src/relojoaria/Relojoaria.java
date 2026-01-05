package relojoaria;

import java.util.ArrayList;
import model.OrdemServico;
import model.OsDAO;
import model.Venda;
import model.VendaDAO;
import service.RelojoariaService;

public class Relojoaria {
    public static void main(String[] args) {
        RelojoariaService service = new RelojoariaService();
        OsDAO osDao = new OsDAO();
        VendaDAO vendaDao = new VendaDAO();

        System.out.println("=== INICIANDO TESTES DO SISTEMA DE RELOJOARIA ===");

        System.out.println("\n[Teste 1] Validando Formatação de Data:");
        String dataEntrada = "22/05/2024 15:30";
        String dataFormatada = service.prepararDataParaMySQL(dataEntrada);
        System.out.println("Original: " + dataEntrada);
        System.out.println("Formatada para o Banco: " + dataFormatada);

        System.out.println("\n[Teste 2] Validando Preço:");
        boolean precoInvalido = service.validarPreco("abc100");
        boolean precoValido = service.validarPreco("150.50");
        System.out.println("Preço 'abc100' é válido? " + precoInvalido);
        System.out.println("Preço '150.50' é válido? " + precoValido);

        System.out.println("\n[Teste 3] Simulando Cadastro de Ordem de Serviço:");
        OrdemServico novaOs = new OrdemServico();
        novaOs.setNomeCliente("Cliente Teste Git");
        novaOs.setTelefone("41 99999-8888");
        novaOs.setServico("Troca de bateria e polimento");
        novaOs.setPreco(85.00);
        novaOs.setDataRecepcao(dataFormatada);
        novaOs.setStatus("Em serviço");

        boolean sucessoOs = osDao.cadastrarOS(novaOs);
        System.out.println("Resultado do cadastro de O.S. no Banco: " + (sucessoOs ? "SUCESSO" : "FALHA"));

        System.out.println("\n[Teste 4] Simulando Cadastro de Venda:");
        Venda novaVenda = new Venda();
        novaVenda.setProdutos("Relógio Casio G-Shock");
        novaVenda.setDescricao("Venda de mostruário");
        novaVenda.setData(dataFormatada);
        novaVenda.setValorTotal(450.00);
        novaVenda.setDesconto(45.00);
        novaVenda.setFormaPagamento("Crédito");

        boolean sucessoVenda = vendaDao.cadastrarVenda(novaVenda);
        System.out.println("Resultado do cadastro de Venda no Banco: " + (sucessoVenda ? "SUCESSO" : "FALHA"));

        System.out.println("\n[Teste 5] Listando Vendas do Banco:");
        ArrayList<Venda> lista = vendaDao.listarVendas();
        if (lista.isEmpty()) {
            System.out.println("Nenhuma venda encontrada ou erro na conexão.");
        } else {
            for (Venda v : lista) {
                System.out.println("ID: " + v.getId() + " | Produto: " + v.getProdutos() + " | Total: R$ " + v.getValorTotal());
            }
        }
        System.out.println("\n=== FIM DOS TESTES ===");
    }
}
