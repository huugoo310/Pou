import java.sql.SQLOutput;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nombreMascota = "";
        String nombreAmo = "";
        String skin;
        boolean repetir = true;

        int Energia = 5;
        int Comida = 5;
        int Felicidad = 5;
        int Dinero = 5;
        int monedas = 5;

        Random random = new Random();
        int croquetasDeLaAbuela = random.nextInt(10);
        int hotDogAsiatico = random.nextInt(10);
        int aceitunasManzanillas = random.nextInt(10);
        int RonCola = random.nextInt(10);

        while (repetir) {

            System.out.println("Introduce tu nombre: ");
            nombreAmo = sc.nextLine();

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

            System.out.println("Tu Mascota ha sido creada\uD83D\uDEE0\uFE0F");
            System.out.println("¿Desea seguir con el proceso de aspecto o volver a crear una nueva?");
            System.out.println("1 = Continuar✅ \n2 = Volver a crear mascota❌");
            int opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.println("Continuando con el proceso...");
                repetir = false;
            } else if (opcion == 2) {
                System.out.println("Volviendo a crear una nueva mascota...");
            } else {
                System.out.println("Opción no válida, volviendo al inicio...");
            }

            boolean faseSecundaria = true;
            while (faseSecundaria) {

                System.out.println("Enegria = " + Energia + " | " + "Comida = " + Comida + " | " + "Felicidad = " + Felicidad + " | " + "Dinero = " + Dinero);
                System.out.println("--------------------------------------------------------");

                System.out.println("Que quieres hacer❔");
                System.out.println("1.Dar de comer\uD83C\uDF74");
                System.out.println("2.Dormir\uD83D\uDECF\uFE0F");
                System.out.println("3.Jugar\uD83C\uDFAE");
                System.out.println("4.Tienda\uD83C\uDFEA");
                System.out.println("5.Ver estado\uD83E\uDEC0");
                System.out.println("6.Salir");

                int opcionMenu = sc.nextInt();


                if (opcionMenu == 1) {
                    System.out.println("Despensa: ");
                    System.out.println("Hambre Actual = " + Comida);
                    System.out.println("1. Croquetas De La Abuela : " + croquetasDeLaAbuela + " \uD83D\uDC75");
                    System.out.println("2. Hot Dog Asiatico: " + hotDogAsiatico + " \uD83C\uDF2D");
                    System.out.println("3. Aceitunas manzanilla: " + aceitunasManzanillas + " \uD83E\uDED2");
                    System.out.println("4. Ron Cola: " + RonCola + " \uD83E\uDD43");
                    System.out.println("5. Salir ⏪");


                    boolean comerMas = true;
                    while (comerMas) {
                        System.out.println("¿Qué quieres darle de comer?");
                        int comidaElegida = sc.nextInt();
                        switch (comidaElegida) {

                            case 1:
                                if (croquetasDeLaAbuela > 0) {
                                    Comida += 3;
                                    Energia -= 1;
                                    System.out.println(nombreMascota + " comio las croquetas de la abuela.");
                                    System.out.println("Su Hambre subio a " + Comida + ".");
                                    System.out.println("Vuelve a darle de comer o pulsa 5 para salir.");
                                } else {
                                    System.out.println("No te quedan croquetas.");
                                }
                                break;


                            case 2:
                                if (hotDogAsiatico > 0) {
                                    Comida += 2;
                                    Energia -= 1;
                                    System.out.println("Le diste un hot dog asiático. ");
                                    System.out.println("Su Hambre subio a " + Comida + ".");
                                    System.out.println("Vuelve a darle de comer o pulsa 5 para salir.");
                                } else {
                                    System.out.println("No te quedan hot dogs.");
                                }
                                break;


                            case 3:
                                if (aceitunasManzanillas > 0) {
                                    Comida += 1;
                                    Energia -= 1;
                                    System.out.println("Le diste aceitunas manzanilla. ");
                                    System.out.println("Su Hambre subio a " + Comida + ".");
                                    System.out.println("Vuelve a darle de comer o pulsa 5 para salir.");
                                } else {
                                    System.out.println("No te quedan aceitunas.");
                                }
                                break;


                            case 4:
                                if (RonCola > 0) {
                                    Comida -= 2;
                                    Felicidad += 2;
                                    Energia += 1;
                                    System.out.println("Tu mascota bebió RonCola... Hambre -2, Energía -1");
                                    System.out.println("Su Hambre ha disminuido a " + Comida + " , pero su felicidad subio 2 puntos");
                                    System.out.println("Vuelve a darle de comer o pulsa 5 para salir.");
                                } else {
                                    System.out.println("No te queda RonCola.");
                                    break;
                                }
                            case 5:
                                System.out.println("Volviendo al menu principal...");
                                comerMas = false;
                                break;

                            default:
                                System.out.println("Opción inválida.");
                        }
                        if (Comida > 10) {
                            Comida = 10;
                        }
                    }

                }

                if (opcionMenu == 2) {
                    if (Energia <= 6) {
                        System.out.println("Quieres mandar a" + nombreMascota + " Dormir? \uD83D\uDECF\uFE0F ");
                        System.out.println("1.SI✅ \n2.NO❌");
                        int opcionDormir = sc.nextInt();
                        if (opcionDormir == 1)
                            Energia += 4;
                        Felicidad -= 1;
                    } else {
                        Energia += 4;
                        Felicidad -= 1;
                    }
                    if (Energia > 10) {
                        Energia = 10;
                    }
                    if (Felicidad > 10) {
                        Felicidad = 10;

                    }
                }

                if (opcionMenu == 3) {
                    System.out.println("JUEGOS DESBLOQUEDOS");
                    System.out.println("1.Piedra, Papel, Tijera\uD83E\uDEA8 \n2.Dados Random\uD83C\uDFB2  \n3.Salir⏪");
                    System.out.println("Que juego quieres jugar: ");
                    int opcionJuego = sc.nextInt();
                    if (opcionJuego == 1) {
                        if (opcionJuego == 1) {
                            System.out.println("Elige piedra, papel o tijera:");
                            String jugador = sc.next().toLowerCase();

                            if (!jugador.equals("piedra") && !jugador.equals("papel") && !jugador.equals("tijera")) {
                                System.out.println("Opción no válida");
                            } else {
                                String[] opcionesppt = {"piedra", "papel", "tijera"};
                                String computadora = opcionesppt[random.nextInt(3)];
                                System.out.println("La mascota eligió: " + computadora);

                                if (jugador.equals(computadora)) {
                                    System.out.println("Empate");
                                } else if (
                                        (jugador.equals("piedra") && computadora.equals("tijera")) ||
                                                (jugador.equals("papel") && computadora.equals("piedra")) ||
                                                (jugador.equals("tijera") && computadora.equals("papel"))
                                ) {
                                    System.out.println("Ganaste");
                                    Felicidad += 2;
                                    Dinero += 3;
                                    Energia -= 2;
                                    monedas += 3;
                                } else {
                                    System.out.println("Perdiste");
                                    Felicidad -= 1;
                                    Energia -= 2;
                                }
                                if (Felicidad > 10) {
                                    Felicidad = 10;
                                }
                                if (Energia > 10) {
                                    Energia = 10;
                                }
                            }
                        }
                    }
                    if (opcionJuego == 2) {
                        int resultadoJugador = random.nextInt(6) + 1;
                        int resultadoMascota = random.nextInt(6) + 1;


                        System.out.println("Tu sacasate: " + resultadoJugador);
                        System.out.println("La mascota saco: " + resultadoMascota);


                        if (resultadoJugador > resultadoMascota) {
                            System.out.println("¡Ganaste!");
                            monedas += 3;
                            Felicidad += 2;
                            Dinero += 3;
                            Energia -= 2;
                        } else if (resultadoJugador < resultadoMascota) {
                            System.out.println("Perdiste...");
                            Felicidad -= 1;
                            Energia -= 2;
                        } else {
                            System.out.println("Empate.");
                        }
                    }

                }

                if (opcionMenu == 4) {
                    boolean enTienda = true;

                    while (enTienda) {
                        System.out.println("TIENDA");
                        System.out.println("------------------------");
                        System.out.println("Tu cuenta de REVOLUT dispone de " + monedas + " monedas");
                        System.out.println("---------------");
                        System.out.println("1. Croquetas De La Abuela (3 monedas cada unidad)");
                        System.out.println("2. Hot Dog Asiatico (2 monedas cada unidad)");
                        System.out.println("3. Aceitunas manzanilla (1 moneda cada unidad)");
                        System.out.println("4. Ron Cola (2 monedas cada unidad)");
                        System.out.println("5. Salir");

                        System.out.println("Elige el producto que quieres comprar: ");
                        int compra = sc.nextInt();

                        if (compra == 5) {
                            System.out.println("Saliendo de la tienda...");
                            enTienda = false;
                            break;
                        }

                        System.out.println("¿Cuántas unidades quieres comprar?");
                        int cantidad = sc.nextInt();

                        switch (compra) {
                            case 1:
                                if (monedas >= 3 * cantidad) {
                                    croquetasDeLaAbuela += cantidad;
                                    monedas -= 3 * cantidad;
                                    System.out.println("Has comprado " + cantidad + " croquetas. Ahora tienes " + croquetasDeLaAbuela + " en la despensa.");
                                } else {
                                    System.out.println("No tienes suficientes monedas.");
                                }
                                break;
                            case 2:
                                if (monedas >= 2 * cantidad) {
                                    hotDogAsiatico += cantidad;
                                    monedas -= 2 * cantidad;
                                    System.out.println("Has comprado " + cantidad + " hot dogs. Ahora tienes " + hotDogAsiatico + " en la despensa.");
                                } else {
                                    System.out.println("No tienes suficientes monedas.");
                                }
                                break;
                            case 3:
                                if (monedas >= 1 * cantidad) {
                                    aceitunasManzanillas += cantidad;
                                    monedas -= 1 * cantidad;
                                    System.out.println("Has comprado " + cantidad + " aceitunas. Ahora tienes " + aceitunasManzanillas + " en la despensa.");
                                } else {
                                    System.out.println("No tienes suficientes monedas.");
                                }
                                break;
                            case 4:
                                if (monedas >= 2 * cantidad) {
                                    RonCola += cantidad;
                                    monedas -= 2 * cantidad;
                                    System.out.println("Has comprado " + cantidad + " Ron Cola. Ahora tienes " + RonCola + " en la despensa.");
                                } else {
                                    System.out.println("No tienes suficientes monedas.");
                                }
                                break;
                            default:
                                System.out.println("Opción inválida.");
                        }

                        System.out.println("Monedas restantes: " + monedas);
                    }
                }
                if (opcionMenu == 5) {
                    if (opcionMenu == 5) {
                        System.out.println("ESTADO DE TU MASCOTA");
                        System.out.println("-----------------------");

                        if (Felicidad > 7 && Comida > 4 && Energia > 5) {
                            System.out.println("Feliz y activo\uD83D\uDE015");
                        } else if (Comida <= 3 && Felicidad > 3 && Energia > 3) {
                            System.out.println("Tiene hambre, deberías darle de comer.");
                        } else if (Energia <= 3 && Felicidad > 3 && Comida > 3) {
                            System.out.println("Está muy cansado, necesita dormir.");
                        } else if (Felicidad <= 3 && Comida > 3 && Energia > 3) {
                            System.out.println("Está triste, juega con él");
                        } else if (Energia > 7 && Comida < 5) {
                            System.out.println("Está hiperactivo.");
                        } else if (Felicidad <= 3 && Comida <= 3 && Energia <= 3) {
                            System.out.println("Está en las últimas...");
                        } else {
                            System.out.println("Está normal, todo en orden.");
                        }
                    }


                }

                if (Energia <= 0 || Felicidad  <= 0 || Comida <= 0) {
                    System.out.println(nombreMascota + " ha pasado a mejor vida.\uD83D\uDC94☠\uFE0F");
                    repetir = true;
                    break;
                }

            }

        }

    }
}
