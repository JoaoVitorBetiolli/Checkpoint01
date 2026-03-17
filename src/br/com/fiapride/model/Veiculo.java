package br.com.fiapride.model;

public class Veiculo {
    private String proprietario;
    private String placa;
    private double nivelCombustivel;

    public void adicionarCombustivel(double quantidade) {
        if (quantidade > 0) {
            this.nivelCombustivel += quantidade;
        }
    }

    public void gastarCombustivel(double quantidade) {
        if (quantidade > 0 && this.nivelCombustivel >= quantidade) {
            this.nivelCombustivel -= quantidade;
        }
    }

    public String getProprietario() { return proprietario; }
    public void setProprietario(String proprietario) { this.proprietario = proprietario; }
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    public double getNivelCombustivel() { return nivelCombustivel; }
    public void setNivelCombustivel(double nivelCombustivel) {
        if (nivelCombustivel >= 0) this.nivelCombustivel = nivelCombustivel;
    }
}