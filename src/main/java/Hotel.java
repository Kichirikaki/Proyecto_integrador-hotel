import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Hotel {

        static Scanner teclado = new Scanner(System.in);
        static double totalServicios = 0;
        static int habVendidas = 0;
        static int totalSalidas=0;
        static String entregarLlaves;

        public static void main(String[] args) {
            // Variables y constantes
            final String CONTRASENA = "Recepcion2026";
            final String USUARIO = "Recepcion";
            final int PRIMERPISO = 4;
            final int SEGUNDOPISO = 6;
            final int TERCERPISO = 5;
            final int PRECIO_SENCILLAS = 800;
            final int PRECIO_DOBLES = 1200;
            final int PRECIO_SUITES = 2000;

            String usuario;
            String contrasena;
            int intentos = 0;
            double total = 0;
            boolean abierto = true;
            boolean ventaHabitaciones = true;



            int[][] habitaciones = new int[3][];
            habitaciones[0] = new int[PRIMERPISO];
            habitaciones[1] = new int[SEGUNDOPISO];
            habitaciones[2] = new int[TERCERPISO];

            int[] hospedajes = new int[15];
            List<String> serviciosExtras = new ArrayList<>();
            List<Integer> precioServicios = new ArrayList<>();

            // Programa
            do {
                System.out.println("Usuario:");
                usuario = teclado.next();

                System.out.println("Contraseña:");
                contrasena = teclado.next();

                if (CONTRASENA.equals(contrasena) && USUARIO.equals(usuario)) {
                    do {
                        int opcion = menuServicios(teclado);
                        switch (opcion) {
                            case 1:
                                do {
                                    String habitacion = hospedaje(teclado);
                                    switch (habitacion.toLowerCase()) {
                                        case "sencilla":

                                            total += registrarHospedaje(0, PRECIO_SENCILLAS, habitaciones, hospedajes, serviciosExtras, precioServicios, teclado);
                                            break;
                                        case "doble":

                                            total += registrarHospedaje(1, PRECIO_DOBLES, habitaciones, hospedajes, serviciosExtras, precioServicios, teclado);
                                            break;
                                        case "suite":

                                            total += registrarHospedaje(2, PRECIO_SUITES, habitaciones, hospedajes, serviciosExtras, precioServicios, teclado);
                                            break;

                                        case "salir":
                                            System.out.println("Deseas salir? (Si/No):");
                                            String confirmarSalida = teclado.next();
                                            if (confirmarSalida.equalsIgnoreCase("si")) {
                                                ventaHabitaciones = false;
                                            } else {
                                                ventaHabitaciones = true;
                                            }
                                            break;
                                        default:
                                            System.err.println("Opción no válida.");
                                            break;
                                    }
                                } while (ventaHabitaciones);
                                break;

                            case 2:
                                entregaLlaves(habitaciones, hospedajes, teclado);

                                break;

                            case 3:
                                // Servicios
                                agregarServiciosExtras(serviciosExtras, precioServicios, teclado);
                                break;

                            case 4:
                                mapa(habitaciones);
                                break;

                            case 5:
                                System.out.println("Deseas salir? (Si/No)");
                                String confirmar = teclado.next();
                                if (confirmar.equalsIgnoreCase("si")) {
                                    System.out.println("El día ha concluido.");
                                    abierto = false;
                                    break;
                                } else {
                                    opcion = 1;
                                    break;
                                }

                            default:
                                System.err.println("Opción de menú no válida.");
                                break;
                        }
                    } while (abierto);
                } else {
                    System.err.println("ERROR: El usuario o la contraseña son incorrectos.");
                    intentos++;
                }

            } while (intentos != 3 && abierto);

            // Estadisticas


            if (!abierto) {
                System.out.println("\n========= RESUMEN DEL DÍA =========");
                System.out.println("Total vendido: $" + total);
                System.out.println("Entradas del dia: " + habVendidas);
                System.out.println("Salidas del dia: " + totalSalidas);
                System.out.println("Total de servicios vendidos: " + totalServicios);
                System.out.println("===================================");
            } else {
                System.err.println("Sistema bloqueado por exceso de intentos fallidos.");
            }
        }


        //metodos --------------------------------------------
        public static int menuServicios(Scanner teclado) {
            System.out.println("\n========= MENU ==========");
            System.out.println("1.- Hospedaje");
            System.out.println("2.- Entrega de llaves");
            System.out.println("3.- Agregar servicios extras");
            System.out.println("4.- Mapa");
            System.out.println("5.- Salir");
            System.out.print("Elige opción: ");
            return teclado.nextInt();
        }

        //MAPA
        public static void mapa(int[][] habitaciones) {
            System.out.println("\n=== MAPA DEL HOTEL ===");
            String[] nPisos = {"1er piso - Sencillas ", "2do piso - Dobles", "3er piso - Suites "};
            for (int i = 0; i < habitaciones.length; i++) {
                System.out.println("\n" + nPisos[i] + ":");
                for (int j = 0; j < habitaciones[i].length; j++) {
                    String estado;
                    if (habitaciones[i][j] == 0) {
                        estado = "Disponible";
                    } else {
                        estado = "Ocupada por " + habitaciones[i][j] + " noches" + "";
                    }

                    System.out.println("  Habitación " + (j + 1) + ": " + estado);
                }
            }
        }

        public static String hospedaje(Scanner teclado) {
            System.out.println("\n=== HOSPEDAJE ===");
            System.out.println("Sencilla - $800");
            System.out.println("Doble - $1,200");
            System.out.println("Suite - $2,000");
            System.out.println("Salir");
            System.out.print("Escribe la opción en minúsculas: ");
            return teclado.next();
        }

        public static void agregarServiciosExtras(List<String> serviciosExtras, List<Integer> precioServicios, Scanner teclado) {
            String continuar;
            do {
                teclado.nextLine();
                System.out.print("\nNombre del nuevo servicio extra: ");
                String nombre = teclado.nextLine();

                System.out.print("Precio del nuevo servicio: $");
                int precio = teclado.nextInt();

                serviciosExtras.add(nombre);
                precioServicios.add(precio);
                System.out.println("Servicio extra " + nombre + " agregado :).");

                System.out.print("¿Quieres agrgar otro servicio? (si/no): ");
                continuar = teclado.next();
            } while (continuar.equalsIgnoreCase("si"));
        }

        public static double registrarHospedaje(int piso, double precioHabitacion, int[][] habitaciones, int[] hospedajes, List<String> serviciosExtras, List<Integer> precioServicios, Scanner teclado) {
            int posHuesped = -1;
            for (int i = 0; i < hospedajes.length; i++) {
                if (hospedajes[i] == 0) {
                    posHuesped = i;
                    break;
                }
            }

            int cuartoLibre = -1;
            for (int j = 0; j < habitaciones[piso].length; j++) {
                if (habitaciones[piso][j] == 0) {
                    cuartoLibre = j;
                    break;
                }
            }

            if (posHuesped == -1 || cuartoLibre == -1) {
                System.out.println("Lo sentimos, no hay habitaciones disponibles de este tipo.");
                return 0;
            }

            System.out.print("¿Cuántas noches de hospedaje?: ");
            int noches = teclado.nextInt();
            double precio;

            if (noches >= 5) {
                precio = (noches * precioHabitacion) * 0.9;
                System.out.println("¡Aplica 10% de descuento por 5 o más noches!");
            } else {
                precio = noches * precioHabitacion;
            }

            if (!serviciosExtras.isEmpty()) {
                System.out.print("¿Deseas agregar un servicio extra al huésped? (si/no): ");
                String respuesta = teclado.next();

                while (respuesta.equalsIgnoreCase("si")) {
                    System.out.println("\n=== SERVICIOS DISPONIBLES ===");
                    for (int i = 0; i < serviciosExtras.size(); i++) {
                        System.out.println("- " + serviciosExtras.get(i) + " $" + precioServicios.get(i));
                    }

                    teclado.nextLine();
                    System.out.print("¿Qué servicio deseas agregar? ");
                    String servicioElegido = teclado.nextLine();

                    boolean encontrado = false;
                    for (int i = 0; i < serviciosExtras.size(); i++) {
                        if (servicioElegido.equalsIgnoreCase(serviciosExtras.get(i))) {
                            precio += precioServicios.get(i);
                            totalServicios += precioServicios.get(i);
                            encontrado = true;
                            System.out.println("Servicio agregado.");
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Servicio no encontrado. Verifica que esté bien escrito.");
                    }

                    System.out.print("¿Deseas agregar otro servicio? (si/no): ");
                    respuesta = teclado.next();
                }
            }

            System.out.println("Habitación asignada: Piso " + (piso + 1) + ", Cuarto " + (cuartoLibre + 1));
            System.out.println("El precio total a pagar es: $" + precio);
            habVendidas++;
            hospedajes[posHuesped] = 1;
            habitaciones[piso][cuartoLibre] = noches;

            return precio;
        }

        public static void entregaLlaves(int[][] habitaciones, int[] hospedajes, Scanner teclado) {
            boolean hayOcupadas = false;

            do {

                System.out.println("\n--- HABITACIONES OCUPADAS ---");
                for (int p = 0; p < habitaciones.length; p++) {
                    String tipo = (p == 0) ? "Sencilla" : (p == 1) ? "Doble" : "Suite";
                    for (int c = 0; c < habitaciones[p].length; c++) {
                        if (habitaciones[p][c] > 0) {
                            System.out.println("Piso " + (p + 1) + " (" + tipo + ") - Habitación " + (c + 1) + " [" + habitaciones[p][c] + " noches]");
                            hayOcupadas = true;
                        }
                    }
                }

                if (!hayOcupadas) {
                    System.out.println("No hay habitaciones ocupadas en este momento.");
                    return;
                }

                System.out.print("\nIngresa el número de piso (1 = Sencilla, 2 = Doble, 3 = Suite): ");
                int piso = teclado.nextInt() - 1;

                if (piso < 0 || piso >= habitaciones.length) {
                    System.out.println("Piso no válido.");
                    return;
                }

                System.out.print("Ingresa el número de habitación (1 a " + habitaciones[piso].length + "): ");
                int cuarto = teclado.nextInt() - 1;

                if (cuarto < 0 || cuarto >= habitaciones[piso].length) {
                    System.out.println("Número de habitación no válido.");
                    return;
                }

                if (habitaciones[piso][cuarto] > 0) {
                    habitaciones[piso][cuarto] = 0;

                    for (int i = 0; i < hospedajes.length; i++) {
                        if (hospedajes[i] == 1) {
                            hospedajes[i] = 0;
                            break;
                        }
                    }

                    System.out.println("Check-out exitoso. La habitación ahora está disponible.");
                    totalSalidas++;
                } else {
                    System.out.println("Esa habitación ya se encuentra vacía.");
                }
                System.out.println("Deseas realizar otra entrega? (si/no)");
                entregarLlaves=teclado.next();
            } while (entregarLlaves.equalsIgnoreCase("si"));
        }
    }