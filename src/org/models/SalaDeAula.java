package org.models;

public class SalaDeAula {
    private String nometurma;

    private int[][] alunonotas;

    public SalaDeAula(){
        this.alunonotas=new int[5][3];
        this.nometurma="turma desconhecida";
    }
    public SalaDeAula(String nometurma,int[][] alunonotas){
        this.alunonotas=alunonotas;
        this.nometurma=nometurma;
    }

    public void imprimirInformacoes(){
        System.out.println("Turma: "+ nometurma);
        System.out.println();
        System.out.println("Notas: ");
        for (int i=0;i<this.alunonotas.length;i++){
            System.out.println("Aluno: "+i);
            for (int x=0;x<this.alunonotas[i].length;x++){
                System.out.println("nota "+alunonotas[i][x]);
            }
        }
    }
    public boolean verificarNotasAcima(int valorminimo){
        boolean resposta=true;
        for (int i=0;i<this.alunonotas.length;i++){
            for (int x=0;x<this.alunonotas[i].length;x++){
               if(valorminimo>alunonotas[i][x]){
                   resposta=false;
                   return resposta;
               }
            }
        }
        return resposta;
    }

}
