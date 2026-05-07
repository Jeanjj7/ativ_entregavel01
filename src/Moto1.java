public class Moto1 extends Veiculo implements Entregavel {

    private Motor motor;

    public Moto1(String modelo, double velocidadeMx, Motor motor) {
        super(modelo, velocidadeMx);
        this.motor = motor;
    }
    @Override
    public void exibir() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Velocidade máxima: " + velocidadeMx);
        motor.exibirMotor();
    }
    @Override
    public void realizarEntrega(String destino) {
        System.out.println("Entrega realizada na: " + destino);
    }
}