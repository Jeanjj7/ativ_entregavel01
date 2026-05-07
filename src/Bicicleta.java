public class Bicicleta extends Veiculo implements Entregavel {

    public Bicicleta(String modelo, double velocidadeMx) {
        super(modelo, velocidadeMx);
    }

    @Override
    public void exibir() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Velocidade máxima: " + velocidadeMx);
    }

    @Override
    public void realizarEntrega(String destino) {
        System.out.println("Entrega realizada na: " + destino);
    }
}