package model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class VendaDAO {
    private conexaoJDBC conn = new conexaoJDBC();

    public boolean cadastrarVenda(Venda venda) {
        String sql = "INSERT INTO vendas (produtos, descricao, data, valorTotal, desconto, formaPagamento) VALUES (?, ?, ?, ?, ?, ?);";
        try {
            conn.conectar();
            PreparedStatement ps = conn.getConexao().prepareStatement(sql);
            ps.setString(1, venda.getProdutos());
            ps.setString(2, venda.getDescricao());
            ps.setString(3, venda.getData());
            ps.setDouble(4, venda.getValorTotal());
            ps.setDouble(5, venda.getDesconto());
            ps.setString(6, venda.getFormaPagamento());

            ps.executeUpdate();
            return true;
        } catch (SQLException se) {
            System.out.println("Erro ao salvar venda: " + se.getMessage());
            return false;
        } finally {
            conn.desconectar();
        }
    }

    public ArrayList<Venda> listarVendas() {
        ArrayList<Venda> lista = new ArrayList<>();
        String sql = "SELECT * FROM vendas;";
        try {
            conn.conectar();
            PreparedStatement ps = conn.getConexao().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Venda v = new Venda();
                v.setId(rs.getInt("id"));
                v.setProdutos(rs.getString("produtos"));
                v.setDescricao(rs.getString("descricao"));
                v.setData(rs.getString("data"));
                v.setValorTotal(rs.getDouble("valorTotal"));
                v.setDesconto(rs.getDouble("desconto"));
                v.setFormaPagamento(rs.getString("formaPagamento"));
                lista.add(v);
            }
        } catch (SQLException se) {
            System.out.println("Erro ao listar: " + se.getMessage());
        } finally {
            conn.desconectar();
        }
        return lista;
    }
}