// Dentro do main...// Fabriquei a primeira (Instância 1)
package br.com.fiapride.main;

// Importamos a classe Passageiro para que o sistema a reconheça
import br.com.fiapride.model.Aviao;

public class SistemaPrincipal {

    public static void main(String[] args) {
Aviao meuAviao = new Aviao("Branco", "Fibra de Carbono", 4);
meuAviao.cor = "Branco";
meuAviao.material = "Fibra de Carbono";
meuAviao.numAsas = 4;
meuAviao.altitude = 0;
// Fabriquei a segunda (Instância 2)
Aviao aviaoDaGol = new Aviao("Laranja", "Fibra de Carbono", 2);
aviaoDaGol.cor = "Laranja";
aviaoDaGol.material = "Fibra de Carbono";
aviaoDaGol.numAsas = 2;
aviaoDaGol.altitude = 15000;

System.out.println("Meu aviao é: " + meuAviao.cor);
System.out.println("Meu aviao é feito de: " + meuAviao.material);
System.out.println("Meu aviao tem: " + meuAviao.numAsas + " asas ");
System.out.println("Conferindo portas do meu aviao:");
meuAviao.aberturaPortas();
System.out.println("Decolando meu aviao...");
meuAviao.decolagem();
System.out.println("Aterrissando meu aviao...");
meuAviao.aterrissagem();


System.out.println("        ");


System.out.println("O aviao da Gol é: " + aviaoDaGol.cor);
System.out.println("O aviao da Gol é feito de: " + aviaoDaGol.material);
System.out.println("O aviao da Gol tem: " + aviaoDaGol.numAsas + " asas ");
System.out.println("Conferindo portas do aviao da Gol:");
aviaoDaGol.aberturaPortas();
System.out.println("Decolando o aviao da Gol...");
aviaoDaGol.decolagem();
System.out.println("Aterrissando o aviao da Gol...");
aviaoDaGol.aterrissagem();


    }
}

