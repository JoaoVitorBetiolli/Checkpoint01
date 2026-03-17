package br.com.fiapride.main;

import br.com.fiapride.model.Veiculo;

public class Principal {
    public static void main(String[] args) {
        Veiculo v1 = new Veiculo();
        
        v1.setProprietario("Carlos");
        v1.setPlaca("ABC-1234");
        v1.setNivelCombustivel(0); 
        
        v1.adicionarCombustivel(50);
        v1.gastarCombustivel(20);
        
        System.out.println("Dono: " + v1.getProprietario() + 
                           " | Placa: " + v1.getPlaca() + 
                           " | Gasolina: " + v1.getNivelCombustivel());
    }
}