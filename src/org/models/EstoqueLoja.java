package org.models;

public class EstoqueLoja {
    private String nomeproduto;
    private int[][] lotequantidade;

    public EstoqueLoja(){
        this.nomeproduto="Produto desconhecidp";
        this.lotequantidade=new int[4][2];
    }
    public EstoqueLoja(String nomeproduto,int[][] lotequantidade){
        this.nomeproduto=nomeproduto;
        this.lotequantidade=lotequantidade;
    }
    public void imprimirEstoque(){
        System.out.println("Nome produto: "+this.nomeproduto);
        for(int i=0;i<this.lotequantidade.length;i++){
            System.out.println("lote:"+i);
            for(int x=0;x<this.lotequantidade[i].length;x++){
                if(x==0) {
                    System.out.println("Disponivel: "+this.lotequantidade[i][x]);
                }else{
                    System.out.println("Vendida"+lotequantidade[i][x]);
                }
            }
        }
    }

    public boolean verificarLoteCritico(int limite){
        boolean resposta=false;
        for(int i=0;i<this.lotequantidade.length;i++) {
            for (int x = 0; x < this.lotequantidade[i].length; x++) {
                if (lotequantidade[i][1] >= limite) {
                    resposta = true;
                    return resposta;
                }
            }
        }
        return resposta;
    }

}
