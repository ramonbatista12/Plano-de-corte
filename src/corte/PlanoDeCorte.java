package corte;

public class PlanoDeCorte {

    private No cabeca;
    private No calda;

    public void insertCorte(Chapa chapaResultante ){
        if(cabeca==null){
            cabeca=new No(null,null,chapaResultante);
            calda=cabeca;
            return;
        }
        if(cabeca.equals(calda)){
            var ausiliar = new No(cabeca,null,chapaResultante);
            cabeca.prosimoPaso=ausiliar;
            calda=ausiliar;
            return;
        }
        var ausiliar =new No(calda,null,chapaResultante);
        calda.prosimoPaso=ausiliar;
        calda=ausiliar;
    }

    public class No{
        No passoAnterior;
        No prosimoPaso;

        Chapa chapaResultante;

        public No(No passoAnterior, No prosimoPaso, Chapa chapaResultante) {
            this.passoAnterior = passoAnterior;
            this.prosimoPaso = prosimoPaso;
            this.chapaResultante = chapaResultante;
        }
    }

    public void printar(){

        System.out.println("\nplano de corte");
        int interacao=0;

        var no = calda;
        int quantidae=(no!=null)?no.chapaResultante.getQuantidade() : 1;
        while (no!=null){
            var s ="-".repeat(interacao);
            System.out.print("|");
            System.out.print(s);
            System.out.println("Corte "+interacao+" Altura "+no.chapaResultante.getAltura()+" largura"+no.chapaResultante.getLargura()+" quntidade "+no.chapaResultante.getQuantidade()+" Sobra "+no.chapaResultante.getSobra());
            no=no.passoAnterior;
            if(no!=null)quantidae*=no.chapaResultante.getQuantidade();
            interacao++;
        }

        System.out.print("Quantidade de pecas : "+quantidae);
    }

}
