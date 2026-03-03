package org.models;

public class MatrizNumerica {
    public String nomematriz;
    public int[][] matriznumero;

    public MatrizNumerica(){
        this.nomematriz="Matriz desconhecida";
        this.matriznumero=new int[3][3];
    }
    public MatrizNumerica(String nomematriz,int[][] matriznumero){
        this.nomematriz=nomematriz;
        this.matriznumero=matriznumero;
    }
    public void imprimirMatriz(){
        System.out.println("Nome: "+this.nomematriz);

        for(int i=0;i<this.matriznumero.length;i++){
            System.out.println("linha"+i);
            for (int x=0;x<this.matriznumero[i].length;x++){
                System.out.println("coluna:"+x);
            }
        }
    }
    public boolean verificarDiagonal(int valorminimo){
        for(int i=0;i<this.matriznumero.length;i++){
            for (int x=0;x<this.matriznumero[i].length;x++){
                if(i==x ||i==0 && x==3||x==0 && i==3){
                    if(this.matriznumero[i][x]>valorminimo){
                        return true;

                    }                }
            }
        }
        return false;
    }
}
