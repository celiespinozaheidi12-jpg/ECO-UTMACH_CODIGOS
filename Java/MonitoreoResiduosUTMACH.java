/**
 * @author Lester Lema
 * Proyecto ECO-UTMACH - Simulacion del Tacho Inteligente
 */
import java.util.Scanner;

public class MonitoreoResiduosUTMACH {

    static final int CANTIDAD_CONTENEDORES = 5;
    static final int MAX_HISTORIAL = 100;

    public static void registrarHistorial(String[] historial, int[] contHist, String mensaje) {
        if (contHist[0] < MAX_HISTORIAL) {
            historial[contHist[0]] = mensaje;
            contHist[0]++;
        }
    }

    public static void abrirTapa(int c, int[][] info, String[] ubicaciones,
            String[] historial, int[] contHist) {
        if (info[c][1] == 0) {
            info[c][1] = 1;
            System.out.println("Persona detectada a 0.5 m o menos.");
            System.out.println("La tapa se abre en " + ubicaciones[c]);
            registrarHistorial(historial, contHist, "Tapa abierta en " + ubicaciones[c]);
        }
    }

    public static void cerrarTapa(int c, int[][] info, String[] ubicaciones,
            String[] historial, int[] contHist) {
        if (info[c][1] == 1) {
            info[c][1] = 0;
            System.out.println("La persona se alejo a mas de 0.5 m.");
            System.out.println("La tapa se cierra en " + ubicaciones[c]);
            registrarHistorial(historial, contHist, "Tapa cerrada en " + ubicaciones[c]);
        }
    }

    public static void revisarNivel(int c, double porcentaje, int[] nivel,
            String[] estado, int[][] info, String[] ubicaciones,
            String[] historial, int[] contHist) {

        nivel[c] = (int) porcentaje;
        info[c][0] = (int) porcentaje;

        if (porcentaje >= 85) {
            estado[c] = "Lleno";

            if (info[c][2] == 0) {
                info[c][2] = 1;
                System.out.println("ALERTA: el tacho de " + ubicaciones[c] + " esta lleno.");
                System.out.println("Se debe cambiar la funda o vaciar el tacho.");
                registrarHistorial(historial, contHist,
                        "ALERTA: tacho lleno en " + ubicaciones[c]);
            }
        } else if (porcentaje >= 60) {
            estado[c] = "Casi lleno";
        } else {
            estado[c] = "Disponible";
        }
    }

    public static void mostrarMenu() {
        System.out.println();
        System.out.println("===== ECO-UTMACH: MONITOREO DE RESIDUOS =====");
        System.out.println("1. Iniciar simulacion automatica de sensores");
        System.out.println("2. Consultar estado de un contenedor");
        System.out.println("3. Consultar historial y alertas");
        System.out.println("4. Registrar vaciado o cambio de funda");
        System.out.println("5. Mostrar resumen general");
        System.out.println("6. Finalizar");
        System.out.print("Seleccione una opcion: ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion;
        int c;
        int paso;

        double distanciaPersona;
        double porcentajeLlenado;

        int[] contHist = {0};
        int[] nivel = new int[CANTIDAD_CONTENEDORES];
        int[][] info = new int[CANTIDAD_CONTENEDORES][3];
        String[] estado = new String[CANTIDAD_CONTENEDORES];
        String[] ubicaciones = {
            "Biblioteca",
            "Bloque A",
            "Comedor",
            "Parqueadero",
            "Canchas deportivas"
        };
        String[] historial = new String[MAX_HISTORIAL];

        for (int i = 0; i < CANTIDAD_CONTENEDORES; i++) {
            nivel[i] = 0;
            estado[i] = "Disponible";
            info[i][0] = 0;
            info[i][1] = 0;
            info[i][2] = 0;
        }

        do {
            mostrarMenu();
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Seleccione el contenedor a simular (1 a 5): ");
                    c = sc.nextInt();

                    if (c >= 1 && c <= 5) {
                        int indice = c - 1;

                        System.out.println("Simulacion automatica iniciada para " + ubicaciones[indice]);
                        System.out.println("La simulacion recorrera lecturas de los sensores.");
                        System.out.println("No debe ingresar distancias.");

                        // Lecturas de ejemplo que simulan los sensores.
                        for (paso = 1; paso <= 4; paso++) {
                            switch (paso) {
                                case 1:
                                    distanciaPersona = 0.80;
                                    porcentajeLlenado = 50;
                                    break;
                                case 2:
                                    distanciaPersona = 0.40;
                                    porcentajeLlenado = 65;
                                    break;
                                case 3:
                                    distanciaPersona = 0.30;
                                    porcentajeLlenado = 90;
                                    break;
                                default:
                                    distanciaPersona = 0.80;
                                    porcentajeLlenado = 90;
                                    break;
                            }

                            System.out.println();
                            System.out.println("Lectura automatica " + paso);
                            System.out.println("Distancia detectada por sensor frontal: "
                                    + distanciaPersona + " m");
                            System.out.println("Nivel detectado por sensor de residuos: "
                                    + porcentajeLlenado + "%");

                            if (distanciaPersona <= 0.5) {
                                abrirTapa(indice, info, ubicaciones, historial, contHist);
                            } else {
                                cerrarTapa(indice, info, ubicaciones, historial, contHist);
                            }

                            revisarNivel(indice, porcentajeLlenado, nivel, estado,
                                    info, ubicaciones, historial, contHist);
                        }

                        System.out.println();
                        System.out.println("Fin de la simulacion de lecturas.");
                    } else {
                        System.out.println("Contenedor invalido.");
                    }
                    break;

                case 2:
                    System.out.print("Numero de contenedor (1 a 5): ");
                    c = sc.nextInt();

                    if (c >= 1 && c <= 5) {
                        int indice = c - 1;
                        System.out.println("Ubicacion: " + ubicaciones[indice]);
                        System.out.println("Nivel: " + nivel[indice] + "%");

                        if (info[indice][1] == 1) {
                            System.out.println("Tapa: Abierta");
                        } else {
                            System.out.println("Tapa: Cerrada");
                        }

                        System.out.println("Estado: " + estado[indice]);

                        if (info[indice][2] == 1) {
                            System.out.println("Alerta pendiente: cambiar la funda o vaciar el tacho.");
                        } else {
                            System.out.println("Sin alerta pendiente.");
                        }
                    } else {
                        System.out.println("Contenedor invalido.");
                    }
                    break;

                case 3:
                    if (contHist[0] == 0) {
                        System.out.println("Aun no hay registros.");
                    } else {
                        System.out.println("===== HISTORIAL Y ALERTAS =====");
                        for (int i = 0; i < contHist[0]; i++) {
                            System.out.println((i + 1) + ". " + historial[i]);
                        }
                    }
                    break;

                case 4:
                    System.out.print("Numero de contenedor atendido (1 a 5): ");
                    c = sc.nextInt();

                    if (c >= 1 && c <= 5) {
                        int indice = c - 1;

                        if (info[indice][2] == 1) {
                            nivel[indice] = 0;
                            info[indice][0] = 0;
                            info[indice][2] = 0;
                            estado[indice] = "Disponible";

                            System.out.println("Cambio de funda o vaciado registrado.");
                            registrarHistorial(historial, contHist,
                                    "Tacho atendido en " + ubicaciones[indice]);
                        } else {
                            System.out.println("Este tacho no tiene una alerta pendiente.");
                        }
                    } else {
                        System.out.println("Contenedor invalido.");
                    }
                    break;

                case 5:
                    System.out.println("===== RESUMEN GENERAL =====");
                    for (int i = 0; i < CANTIDAD_CONTENEDORES; i++) {
                        System.out.println(ubicaciones[i] + ": "
                                + nivel[i] + "% - " + estado[i]);
                    }
                    break;

                case 6:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion no valida.");
                    break;
            }

        } while (opcion != 6);

        sc.close();
    }
}
