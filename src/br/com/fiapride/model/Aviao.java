package br.com.fiapride.model;
public class Aviao { // <-- Use o nome do SEU objeto    
    // As características que você pensou    
    public String cor;
    public String material;
    public int numAsas;
    public double altitude;
    public boolean portasAbertas;

    public Aviao(String cor, String material, int numAsas) {
        this.cor = cor;
        this.material = material;
        this.numAsas = numAsas;
        this.altitude = 0; // Inicialmente no solo
        this.portasAbertas = false;
    }

    public void aberturaPortas() {
        if (this.altitude == 0) {
            System.out.println("Portas abertas. Alt");
            return;
        }
        System.out.println("Portas fechadas. Altitude: " + altitude + " metros.");
    }

    public void decolagem() {
        if (this.altitude == 0 && 
           this.portasAbertas == false) {
            this.altitude = 10000; // Decola para 10.000 metros
            System.out.println("Decolando... Altitude atual: " + altitude + " metros.");
            return;
        }
        System.out.println("Já está no ar. Altitude atual: " + altitude + " metros.");
    }

    public void aterrissagem() {
        if (this.altitude > 0 && !this.portasAbertas) {
            this.altitude = 0; // Aterrissa no solo
            System.out.println("Aterrissando... Altitude atual: " + altitude + " metros.");
            return;
        }
        System.out.println("Já está no solo. Altitude atual: " + altitude + " metros.");
    }
}
