package pet;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Virtual {

    public static void main(String[] args) {

        int elegirMascota;
        String nombreMascota;
        int energia;
        int estadoAnimo;
        int peso;
        int higiene;
        String aseo;
        int seleccionAcciones;
        boolean menu = true;


        elegirMascota = seleccionarMascota();
        nombreMascota = nombrarMascota();

        Mascotas mascota = new Mascotas(nombreMascota);

        estadoAnimo = mascota.getEstadoAnimo();
        higiene = mascota.getHigiene();
        peso = mascota.getPeso();
        energia = mascota.getEnergia();

        aseo = devolverAseo(elegirMascota);

        mascota.mostrarAtributos();
        do {

            mascota.mostrarMenu(aseo);
            seleccionAcciones = seleccionarAcciones();
            switch (seleccionAcciones) {
                case 1:
                    mascota.dormir(energia, estadoAnimo, elegirMascota);
                    break;
                case 2:
                    mascota.jugar(energia, estadoAnimo);
                    break;
                case 3:
                    mascota.comer(energia, higiene, peso);
                    break;
                case 4:
                    mascota.asear(energia, higiene, estadoAnimo, elegirMascota);
                    break;
                case 5:
                    mascota.salir();
                    break;

            }

            estadoAnimo = mascota.getEstadoAnimo();
            higiene = mascota.getHigiene();
            peso = mascota.getPeso();
            energia = mascota.getEnergia();

            if  (energia > 100 || energia <= 0 || peso > 100 || peso <= 0 || estadoAnimo > 100 || estadoAnimo <= 0 || higiene > 100 || higiene <= 0) {
                System.out.println("Oh no, tú mascota ha muerto ");
                menu = false;
            } else {
                menu = true;
            }
        } while (menu);
        mascota.mostrarAtributos();
    }

    public static int seleccionarMascota() {
        Scanner sc = new Scanner(System.in);

        int mascota = 0;
        boolean repetir = false;
        do {
            try {
                System.out.println("Selecciona tú mascota virtual \n1)Perro\n2)Gato");
                mascota = sc.nextInt();

                if (mascota == 1) {
                    System.out.println("Has seleccionado un perro ...Guau");
                    repetir = true;
                } else if (mascota == 2) {
                    System.out.println("Has seleccionado un gato...miauuu");
                    repetir = true;
                } else {
                    System.out.println("solo ingrese opciones permitidas");
                }
            } catch (InputMismatchException e) {
                System.out.println("ingresa solo numeros, no letras");
                sc.nextLine();
            }
        } while (!repetir);
        return mascota;
    }

    public static String nombrarMascota() {
        Scanner sc = new Scanner(System.in);

        String nombrarMascota;
        System.out.println("Ingrese el nombre de la mascota ");
        nombrarMascota = sc.nextLine();

        return nombrarMascota;
    }

    public static String devolverAseo(int mascota) {

        String aseo;
        if (mascota == 1) {
            aseo = "Duchar";
        } else {
            aseo = "Autolimpieza";
        }
        return aseo;
    }



    public static int seleccionarAcciones() {
        Scanner sc = new Scanner(System.in);
        int seleccion = -1;
        boolean repetir = false;
        do {
            try {
                System.out.println("ingrese una opción ");
                seleccion = sc.nextInt();
                if (seleccion > 0 && seleccion < 6) {
                    repetir = true;

                } else {
                    System.out.println("Solo opciones pemitidas");
                }
            } catch (InputMismatchException e) {
                System.out.println("ingresa solo numeros, no letras");
                sc.nextLine();
            }
        } while (!repetir);
        return seleccion;
    }

}