// Dentro do main...// Fabriquei a primeira (Instância 1)
package br.com.fiapride.main;

// Importamos a classe Passageiro para que o sistema a reconheça
import br.com.fiapride.model.Aviao;

public class SistemaPrincipal {

    public static void main(String[] args) {
Aviao meuAviao = new Aviao();
meuAviao.cor = "Branco";
meuAviao.material = "Fibra de Carbono";
meuAviao.numAsas = 4;
// Fabriquei a segunda (Instância 2)
Aviao aviaoDaGol = new Aviao();
aviaoDaGol.cor = "Laranja";
aviaoDaGol.material = "Fibra de Carbono";
aviaoDaGol.numAsas = 2;
System.out.println("Meu aviao é: " + meuAviao.cor);
System.out.println("Meu aviao é feito de: " + meuAviao.material);
System.out.println("Meu aviao tem: " + meuAviao.numAsas + " asas ");
System.out.println("        ");
System.out.println("O aviao da Gol é: " + aviaoDaGol.cor);
System.out.println("O aviao da Gol é feito de: " + aviaoDaGol.material);
System.out.println("O aviao da Gol tem: " + aviaoDaGol.numAsas + " asas ");
    }
}
