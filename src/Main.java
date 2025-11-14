import java.sql.SQLOutput;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nombreMascota;
        String skin;
        boolean repetir = true;
        int Energia = 5;
        int Hambre = 5;
        int Felicidad = 5;
        int Dinero = 5;
        Random random = new Random();

        while (repetir) {

            System.out.println("Introduce tu nombre: ");
            String nombreAmo = sc.nextLine();

            System.out.println("Introduce el nombre de tu Mascota:  ");
            nombreMascota = sc.nextLine();

            System.out.println("Buenas " + nombreAmo + ", mi nombre es " + nombreMascota + ".");


            System.out.println("SKINS PREDETERMINADAS");
            System.out.println("TERRESTRES");
            System.out.println("1.\uD83E\uDD8D");
            System.out.println("2.\uD83E\uDDA7");
            System.out.println("3.\uD83D\uDC1B ");
            System.out.println("4.\uD83E\uDDA3");
            System.out.println("5.\uD83E\uDD95");
            System.out.println("MARINAS");
            System.out.println("6.\uD83D\uDC19");
            System.out.println("7.\uD83E\uDDAD");
            System.out.println("Exclusive skin: \uD83E\uDD96");
            int opcionesSkin = sc.nextInt();
            switch (opcionesSkin) {
                case 1:
                    skin = "\uD83E\uDD8D";
                    System.out.println("SKIN: \uD83E\uDD8D");
                    break;
                case 2:
                    skin = "\uD83E\uDDA7";
                    System.out.println("SKIN: \uD83E\uDDA7");
                    break;
                case 3:
                    skin = "\uD83D\uDC1B";
                    System.out.println("SKIN: \uD83D\uDC1B");
                    break;
                case 4:
                    skin = "\uD83E\uDDA3";
                    System.out.println("SKIN: \uD83E\uDDA3");
                    break;
                case 5:
                    skin = "\uD83E\uDD95";
                    System.out.println("SKIN: \uD83E\uDD95");
                    break;
                case 6:
                    skin = "\uD83D\uDC19";
                    System.out.println("SKIN: \uD83D\uDC19");
                    break;
                case 7:
                    skin = "\uD83E\uDDAD";
                    System.out.println("SKIN: \uD83E\uDDAD");
                    break;
            }
            salto();
            System.out.println("Tu Mascota ha sido creada.");
            System.out.println("¿Desea seguir con el proceso de aspecto o volver a crear una nueva?");
            System.out.println("1 = Continuar \n2 = Volver a crear mascota");
            int opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.println("Continuando con el proceso...");
                repetir = false;
            } else if (opcion == 2) {
                System.out.println("Volviendo a crear una nueva mascota...");
            } else {
                System.out.println("Opción no válida, volviendo al inicio...");
            }

            System.out.println("Enegria = " + Energia + " | " + "Comida = " + Hambre + " | " + "Felicidad = " + Felicidad + " | " + "Dinero = " + Dinero);
            System.out.println("--------------------------------------------------------");

            System.out.println("Que quieres hacer?");
            System.out.println("1.Dar de comer");
            System.out.println("2.Jugar");
            System.out.println("3.Dormir");
            System.out.println("4.Tienda");
            System.out.println("5.Ver estado");
            System.out.println("6.Salir");
        }

        int opcionesComida = sc.nextInt();
        salto();
        while (true) {
            if (opcionesComida == 1) {
                System.out.println("Inventario");
                int croquetasDeLaAbuela = random.nextInt(10);
                int hotDogAsiatico = random.nextInt(10);
                int aceitunasManzanillas = random.nextInt(10);
                int RonCola = random.nextInt(10);
                System.out.println("Croquetas De La Abuela : " + croquetasDeLaAbuela);
                System.out.println("Hot Dog Asiatico: " + hotDogAsiatico);
                System.out.println("Aceitunas manzanilla: " + aceitunasManzanillas);
                System.out.println("Ron Cola: " + RonCola);
                break;

            }
        }
    }

    public static void salto() {
        for (int i = 0; i < 50; i++) {
            System.out.println("");
        }
    }
}
