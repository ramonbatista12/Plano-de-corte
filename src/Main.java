import corte.Cortador;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        var cortador = new Cortador();
        cortador.montarChapaParaCorte(185,275);
        cortador.montarPecca(91,61,0.5);

        cortador.cortar();

        cortador.printar();
    }
}