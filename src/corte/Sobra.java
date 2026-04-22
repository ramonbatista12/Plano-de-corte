package corte;

public class Sobra {
    private double aultur,largura;

    public Sobra(double largura, double aultur) {
        this.largura = largura;
        this.aultur = aultur;
    }

    public double getAultur() {
        return aultur;
    }

    public void setAultur(double aultur) {
        this.aultur = aultur;
    }

    public double getLargura() {
        return largura;
    }

    public void setLargura(double largura) {
        this.largura = largura;
    }


    @Override
    public String toString() {
        return "Sobra : Altura  "+aultur+" largura "+largura;
    }
}
