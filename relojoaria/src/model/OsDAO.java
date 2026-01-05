package model;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class OsDAO {
    private conexaoJDBC conn = new conexaoJDBC();

    public boolean cadastrarOS(OrdemServico os) {
        String sql = "INSERT INTO ordemServico (nomeCliente, telefone, servico, preco, dataRecepcao, formaPagamento, jaPago, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?);";
        try {
            conn.conectar();
            PreparedStatement ps = conn.getConexao().prepareStatement(sql);
            ps.setString(1, os.getNomeCliente());
            ps.setString(2, os.getTelefone());
            ps.setString(3, os.getServico());
            ps.setDouble(4, os.getPreco());
            ps.setString(5, os.getDataRecepcao());
            ps.setString(6, os.getFormaPagamento());
            ps.setString(7, os.getJaPago());
            ps.setString(8, os.getStatus());

            ps.executeUpdate();
            return true;
        } catch (SQLException se) {
            System.out.println("Erro ao registrar OS: " + se.getMessage());
            return false;
        } finally {
            conn.desconectar();
        }
    }

    public ArrayList<OrdemServico> listarPorStatus(String filtroStatus) {
        ArrayList<OrdemServico> lista = new ArrayList<>();
        String sql = "SELECT * FROM ordemServico WHERE status = ?;";
        try {
            conn.conectar();
            PreparedStatement ps = conn.getConexao().prepareStatement(sql);
            ps.setString(1, filtroStatus);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                OrdemServico os = new OrdemServico();
                os.setId(rs.getInt("id"));
                os.setNomeCliente(rs.getString("nomeCliente"));
                os.setPreco(rs.getDouble("preco"));
                os.setStatus(rs.getString("status"));
                os.setDataRecepcao("dataRecepcao");
                os.setFormaPagamento("formaPagamento");
                os.setJaPago("jaPago");
                os.setPreco(rs.getDouble("preco"));
                os.setServico("servico");
                lista.add(os);
            }
        } catch (SQLException se) {
            System.out.println("Erro ao filtrar OS: " + se.getMessage());
        } finally {
            conn.desconectar();
        }
        return lista;
    }

    public boolean excluirOS(int id) {
        String sql = "DELETE FROM ordemServico WHERE id = ?";
        try {
            conn.conectar();
            PreparedStatement ps = conn.getConexao().prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException se) {
            return false;
        } finally {
            conn.desconectar();
        }
    }
}