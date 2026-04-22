package corte;

public class Cortador {
    private Chapa chapaParacorte;
    private Chapa peca;

    private PlanoDeCorte planoDeCorte1;

    private PlanoDeCorte planoDeCorte2;

    public Cortador(){
        this.planoDeCorte1 = new PlanoDeCorte();
        this.planoDeCorte2= new PlanoDeCorte();
    }

    public void montarPecca(double autura,double largura ,double sera){
        peca=new Chapa(largura+sera,autura+sera);
        peca.setQuantidade(1);
        System.out.println("peca montada "+peca);

    }

    public void montarChapaParaCorte(double autura,double largura){
        chapaParacorte=new Chapa(largura,autura);
        chapaParacorte.setQuantidade(1);
        System.out.println("Chapa montada "+chapaParacorte);
    }

    public void cortar(){
        System.out.println("Simulando planao de  corte 1 .......");
        System.out.println("\s");
        corteRecursivo(chapaParacorte,peca,true,planoDeCorte1);

        System.out.println("Simulando planao de  corte 2 .......");
        corteRecursivo(chapaParacorte,peca,false,planoDeCorte2);
    }

    /**posicao representa pesa na posicao vertical alturachapa/larguraPeca*/

   public Chapa corteRecursivo(Chapa chapa,Chapa peca,boolean autura,PlanoDeCorte planoDeCorte ){
       System.out.print("------------//--------------//-----------------");
          System.out.println("Chapa "+chapa+" peca "+peca);
          int quantidadeVertical=0;
          int quantidadeHorizontal=0;
          Chapa chapaAux;
          Sobra sobra;

           System.out.println("Pensando em como cortar ");


            if(autura){
                if(chapa.getAltura()<= peca.getAltura()&& chapa.getLargura()<= peca.getAltura()) return  chapa;
                System.out.println("cortando pela autura da peca ");
            quantidadeVertical = (int) (chapa.getAltura() / peca.getAltura());
            quantidadeHorizontal=(int) (chapa.getLargura()/ peca.getAltura());
            System.out.println("Se cortar "+peca.getAltura()+" por "+chapa.getLargura()+" resulta em "+quantidadeVertical+" cortes");
           System.out.println("Se cortar "+peca.getAltura()+" por "+chapa.getAltura()+" resulta em "+quantidadeHorizontal+" cortes");
            if(quantidadeVertical>quantidadeHorizontal){
                chapaAux=new Chapa(peca.getAltura(), chapa.getLargura());
                chapaAux.setQuantidade(quantidadeHorizontal);
                var sobraMedida =(quantidadeVertical* peca.getAltura())-chapa.getAltura();
                sobra=new Sobra(sobraMedida,chapa.getLargura());
                corteRecursivo(chapaAux,peca,!autura,planoDeCorte);

            }
            else{
                chapaAux=new Chapa(peca.getAltura(), chapa.getAltura());
                chapaAux.setQuantidade(quantidadeHorizontal);
                var sobraMedida =(quantidadeHorizontal* peca.getLargura())-chapa.getAltura();
                sobra=new Sobra(sobraMedida,chapa.getAltura());
                 corteRecursivo(chapaAux,peca,!autura,planoDeCorte);
            }

            planoDeCorte.insertCorte(chapaAux);
            chapaAux.setSobra(sobra);
            System.out.println("Corte feito "+chapaAux);
            return chapaAux;
            }
       if(chapa.getAltura()<= peca.getLargura()&&chapa.getLargura()<=peca.getLargura())return chapa;
       System.out.println("cortando pela largura da peca ");
       quantidadeVertical=(int)(chapa.getAltura()/peca.getLargura());
       quantidadeHorizontal=(int) (chapa.getLargura()/ peca.getLargura());
       System.out.println("Se cortar "+peca.getLargura()+" por "+chapa.getLargura()+" resulta em "+quantidadeVertical+" cortes");
       System.out.println("Se cortar "+peca.getLargura()+" por "+chapa.getAltura()+" resulta em "+quantidadeHorizontal+" cortes");
       if(quantidadeVertical>quantidadeHorizontal){
                chapaAux=new Chapa(peca.getLargura(), chapa.getLargura());
                chapaAux.setQuantidade(quantidadeVertical);
                var sobraMdida = (quantidadeVertical*peca.getLargura())-chapa.getAltura();
                sobra=new Sobra(sobraMdida,chapa.getLargura());
                corteRecursivo(chapaAux,peca,!autura,planoDeCorte);


        }
       else {
           chapaAux=new Chapa(peca.getLargura(), chapa.getAltura());
           chapaAux.setQuantidade(quantidadeHorizontal);
           var sobraMdida = (quantidadeHorizontal*peca.getLargura())-chapa.getLargura();
           sobra= new Sobra(sobraMdida,chapa.getAltura());
            corteRecursivo(chapaAux,peca,!autura,planoDeCorte);
       }
       System.out.println("Corte feito "+chapaAux);
       //planoDeCorte1.insertCorte(resultante);
       planoDeCorte.insertCorte(chapaAux);
       chapaAux.setSobra(sobra);
       return chapaAux;




   }

   public void printar(){

       System.out.println("\n------------------------plano de corte 1---------------------\n");
       planoDeCorte1.printar();
       System.out.println("\n------------------------pLano de corte 2----------------------\n");
       planoDeCorte2.printar();
   }


}
