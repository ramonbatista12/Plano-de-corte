import corte.Cortador;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        var cortador = new Cortador();
        cortador.montarChapaParaCorte(275,185);
        cortador.montarPecca(2.5,2.5,0.5);

        cortador.cortar();

        cortador.printar();
    }
}