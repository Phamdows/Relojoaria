package service;

import model.OrdemServico;
import javax.swing.JOptionPane;

public class RelojoariaService {

    // Regra de Negócio: Validação de Preço
    public boolean validarPreco(String precoStr) {
        if (precoStr.matches(".*[^0-9.,].*") || precoStr.isEmpty()) {
            return false; 
        }
        return true;
    }

    // Refatoração: Centralização da lógica de data que estava repetida nos DAOs
    public String prepararDataParaMySQL(String dataBr) {
        try {
            String[] partes = dataBr.split(" ");
            String[] dataRef = partes[0].split("/");
            return dataRef[2] + "-" + dataRef[1] + "-" + dataRef[0] + (partes.length > 1 ? " " + partes[1] : "");
        } catch (Exception e) {
            return dataBr;
        }
    }
}