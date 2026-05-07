import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Moto1 moto = new Moto1("Honda NC750X", 220.0, new Motor(745));
        Bicicleta bike = new Bicicleta("Caloi da feira do troca", 80.0);
        ArrayList<Veiculo> lista = new ArrayList<>();
        lista.add(moto);
        lista.add(bike);

        for (Veiculo v : lista) {
            v.exibir();

            if (v instanceof Moto1) {
                ((Entregavel) v).realizarEntrega("Rua das graças da bilola");
            }
            else if (v instanceof Bicicleta) {
            ((Entregavel) v).realizarEntrega("Rua das bixas");
        }

            System.out.println("------------------------------");
        }
    }
}