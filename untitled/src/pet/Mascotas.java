package pet;

import java.util.Random;

public class Mascotas {

    /**

     */
    private String nombre;
    private int energia;
    private int estadoAnimo;
    private int higiene;
    private int peso;

    public Mascotas() {
    }

    public Mascotas(String nombre) {
        this.nombre = nombre;
        this.energia = aleatoriorizarEstadisticas();
        this.estadoAnimo = aleatoriorizarEstadisticas();
        this.higiene = aleatoriorizarEstadisticas();
        this.peso = aleatoriorizarEstadisticas();
    }

    public int getEstadoAnimo() {
        return this.estadoAnimo;
    }

    public int getHigiene() {
        return this.higiene;
    }

    public int getEnergia() {
        return this.energia;
    }

    public int getPeso() {
        return this.peso;
    }

    public int aleatoriorizarEstadisticas() {
        Random aleatorio = new Random();
        int numeroAleatorio;
        numeroAleatorio = aleatorio.nextInt(40, 60);
        return numeroAleatorio;
    }

    void mostrarAtributos() {

        System.out.println("\nAtributos:");
        System.out.println("Energia: " + this.energia);
        System.out.println("Higiene: " + this.higiene);
        System.out.println("Peso: " + this.peso);
        System.out.println("Estado de animo: " + this.estadoAnimo);
    }

    void mostrarMenu(String aseo) {

        System.out.println("\n¿Qué quieres hacer hoy?");
        System.out.println("1)Dormir");
        System.out.println("2)Jugar");
        System.out.println("3)Comer");
        System.out.println("4)" + aseo);
        System.out.println("5)Salir");
    }

    void dormir(int energia, int estadoAnimo, int tipomascota) {
        final int ENERGI;

        int estadoDAnimo = 10;
        System.out.println("Dormir");
        if (tipomascota == 1) {
            ENERGI = 25;
            this.energia = ENERGI + energia;
            System.out.println("Energia + " + ENERGI);


        } else {
            ENERGI = 20;
            this.energia = ENERGI + energia;
            System.out.println("\nEnergia +" + ENERGI);

        }
        this.estadoAnimo = estadoAnimo + estadoDAnimo;
        System.out.println("Estado animo +" + estadoDAnimo);

        System.out.println("Energia: " + this.energia);
        System.out.println("Estado de animo: " + this.estadoAnimo);
    }

    void jugar(int energia, int estadoAnimo) {
        int energi = 20;
        int estadoDAnimo = 20;
        System.out.println("\njugar");

        this.energia = energia - energi;
        this.estadoAnimo = estadoAnimo + estadoDAnimo;

        System.out.println("energia -" + energi);
        System.out.println("estado animo +" + estadoDAnimo);

        System.out.println("Energia: " + this.energia);
        System.out.println("Estado animo: " + this.estadoAnimo);

    }

    void comer(int energia, int higiene, int peso) {
        int energi = 10;
        int higien = 15;
        int pes = 10;

        this.energia = energia + energi;
        this.higiene = higiene - higien;
        this.peso = peso + pes;

        System.out.println("\nComer");
        System.out.println("Energia +" + energi);
        System.out.println("Higiene -" + higien);
        System.out.println("Peso +" + pes);
        System.out.println("Energia: " + this.energia);
        System.out.println("Higiene: " + this.higiene);
        System.out.println("Peso: " + this.peso);

    }

    void asear(int energia, int higiene, int estadoAnimo, int tipomascota) {
        int energi;
        int higien;
        int estadoDAnimo;

        if (tipomascota == 1) {
            energi = 10;
            higien = 25;
            estadoDAnimo = 15;
            this.energia = energia - energi;
            this.higiene = higiene + higien;
            this.estadoAnimo = estadoAnimo - estadoDAnimo;

            System.out.println("Duchar");
            System.out.println("Energia -" + energi);
            System.out.println("Higiene +" + higien);
            System.out.println("Estado animo -" + estadoDAnimo);
            System.out.println("Energia: " + this.energia);
            System.out.println("Higiene: " + this.higiene);
            System.out.println("Estado de Animo: " + this.estadoAnimo);

        } else {
            energi = 5;
            higien = 25;
            estadoDAnimo = 5;
            this.energia = energia - energi;
            this.higiene = higiene + higien;
            this.estadoAnimo = estadoAnimo + estadoDAnimo;

            System.out.println("Autolimpieza");
            System.out.println("Energia -" + energi);
            System.out.println("Higiene +" + higiene);
            System.out.println("Estado de Animo +" + higiene);
            System.out.println("Energia: " + this.energia);
            System.out.println("Higiene: " + this.higiene);
            System.out.println("Estado de Animo: " + this.estadoAnimo);
        }

    }

    void salir() {
        System.out.println("salir del programa");

    }
}
