package org.models;

public class Cinema {
    private String nomecinema;

    private boolean[][] assentos;

    public Cinema(){
        this.nomecinema="Cinema Desconecido";
        this.assentos=new boolean[5][5];
    }

    public Cinema(String nomecinema, boolean[][] assentos){
        this.nomecinema=nomecinema;
        this.assentos=assentos;
    }

    public void imprimirAcessentos(){
        System.out.println("Nome: "+this.nomecinema);

        for (int i=0;i<this.assentos.length;i++){
            for (int x=0;x<this.assentos[i].length;x++){
                System.out.println("Asentos:"+this.assentos[i][x]);
            }
        }
    }
    public boolean verificarLotacaoFileira(int numeroFila,int limite){
        boolean resposta=false;
        int valor=0;
        for(int i=0;i<this.assentos[numeroFila].length;i++){
            if(this.assentos[numeroFila][i]==true){
                valor++;
            }
        }
        if(valor>limite){
            resposta=true;
        }
        return resposta;
    }

}
