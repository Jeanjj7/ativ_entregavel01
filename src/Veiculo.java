public abstract class Veiculo {

    protected String modelo;
    protected double velocidadeMx;

    public Veiculo(String modelo, double velocidadeMx) {
        this.modelo = modelo;
        this.velocidadeMx = velocidadeMx;
    }

    public abstract void exibir();
}