import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int MAX_FIL_YODA = 10;
        int MAX_COL_YODA = 10;
        int MAX_FIL_DM = 10;
        int MAX_COL_DM = 10;
        char YODA = 'Y';
        char LIBRE = 'L';
        char DM = 'D';
        char MURO = 'M';
        char VADER = 'V';
        char POCIMA = 'P';
        boolean yodaActive = true;
        boolean dmActive = false;
        // NO VOY A UTILIZAR FUNCIONES/PROCEDIMIENTOS
        char[][] tableroYoda = new char[MAX_FIL_YODA][MAX_COL_YODA];
        char[][] tableroDM = new char[MAX_FIL_DM][MAX_COL_DM];
        Random aleat = new Random();
        // PREGUNTAS DE LAS POCIMAS DE YODA (cada respuesta en la misma posicion que su pregunta)
        String[] preguntasYoda = {
                "¿Cuántas patas tiene una araña?",
                "¿Cuál es la capital de Francia?",
                "¿Cuánto es 7 x 8?",
                "¿De qué color es el sable láser de Yoda?",
                "¿Cuántos días tiene una semana?",
                "¿Cuál es la capital de Italia?",
                "¿Cuánto es 12 x 12?",
                "¿Cuántos meses tiene un año?",
                "¿Qué planeta es conocido como el planeta rojo?",
                "¿Cuántos lados tiene un hexágono?",
                "¿Cuál es el océano más grande del mundo?",
                "¿Cuánto es 100 dividido entre 4?",
                "¿En qué continente está Egipto?",
                "¿Cuántos jugadores tiene un equipo de fútbol en el campo?",
                "¿Cómo se llama el padre de Luke Skywalker? (nombre de Sith)",
                "¿Cuál es el animal más grande del mundo?",
                "¿Cuántos minutos tiene una hora?",
                "¿Qué gas respiramos para vivir?",
                "¿Cuál es el río que pasa por Zaragoza?",
                "¿Cuánto es 9 + 10?"
        };
        String[] respuestasYoda = {
                "8",
                "Paris",
                "56",
                "verde",
                "7",
                "Roma",
                "144",
                "12",
                "Marte",
                "6",
                "Pacifico",
                "25",
                "Africa",
                "11",
                "Vader",
                "ballena",
                "60",
                "oxigeno",
                "Ebro",
                "19"
        };
        // PREGUNTAS DE LAS POCIMAS DE DM
        String[] preguntasDM = {
                "¿Cuál es la capital de España?",
                "¿Cuánto es 6 x 7?",
                "¿Cuántas horas tiene un día?",
                "¿Cuál es el planeta más grande del sistema solar?",
                "¿Cuántos lados tiene un triángulo?",
                "¿Cuál es la capital de Portugal?",
                "¿Cuánto es 15 + 27?",
                "¿Cuántas semanas tiene un año?",
                "¿De qué color es el cielo en un día despejado?",
                "¿Cuántos segundos tiene un minuto?",
                "¿Qué animal es conocido como el rey de la selva?",
                "¿Cuánto es 81 dividido entre 9?",
                "¿Cuál es la capital de Alemania?",
                "¿Cuántas patas tiene un insecto?",
                "¿De qué color es el sable láser de Darth Vader?",
                "¿Cuál es el metal más usado para hacer cables eléctricos?",
                "¿Cuántos centímetros tiene un metro?",
                "¿En qué estación del año cae la Navidad en España?",
                "¿Cuál es la montaña más alta del mundo?",
                "¿Cuánto es 3 al cubo?"
        };
        String[] respuestasDM = {
                "Madrid",
                "42",
                "24",
                "Jupiter",
                "3",
                "Lisboa",
                "42",
                "52",
                "azul",
                "60",
                "leon",
                "9",
                "Berlin",
                "6",
                "rojo",
                "cobre",
                "100",
                "invierno",
                "Everest",
                "27"
        };
        // PARA QUE NO SE REPITAN LAS PREGUNTAS
        boolean[] usadasYoda = new boolean[preguntasYoda.length];
        boolean[] usadasDM = new boolean[preguntasDM.length];
        int filaAl = -1;
        int colAl = -1;

        // ================= TABLERO YODA =================
        for (int i = 0; i < MAX_FIL_YODA; i++) {
            for (int j = 0; j < MAX_COL_YODA; j++) {
                tableroYoda[i][j] = LIBRE;
            }
        }
        // 1 YODA
        do {
            filaAl = aleat.nextInt(MAX_FIL_YODA);
            colAl = aleat.nextInt(MAX_COL_YODA);
        } while (tableroYoda[filaAl][colAl] != LIBRE);
        tableroYoda[filaAl][colAl] = YODA;
        // OFICIALIZO LAS POSICIONES DE MI YODA
        int filaOficialYoda = filaAl;
        int columnaOficialYoda = colAl;
        // FIN
        for (int i = 0; i < 10; i++) {
            do {
                filaAl = aleat.nextInt(MAX_FIL_YODA);
                colAl = aleat.nextInt(MAX_COL_YODA);
            } while (tableroYoda[filaAl][colAl] != LIBRE);
            tableroYoda[filaAl][colAl] = MURO;
        }
        for (int i = 0; i < 7; i++) {
            do {
                filaAl = aleat.nextInt(MAX_FIL_YODA);
                colAl = aleat.nextInt(MAX_COL_YODA);
            } while (tableroYoda[filaAl][colAl] != LIBRE);
            tableroYoda[filaAl][colAl] = VADER;
        }
        for (int i = 0; i < 5; i++) {
            do {
                filaAl = aleat.nextInt(MAX_FIL_YODA);
                colAl = aleat.nextInt(MAX_COL_YODA);
            } while (tableroYoda[filaAl][colAl] != LIBRE);
            tableroYoda[filaAl][colAl] = POCIMA;
        }

        // ================= TABLERO DM =================
        for (int i = 0; i < MAX_FIL_DM; i++) {
            for (int j = 0; j < MAX_COL_DM; j++) {
                tableroDM[i][j] = LIBRE;
            }
        }
        // 1 DM
        do {
            filaAl = aleat.nextInt(MAX_FIL_DM);
            colAl = aleat.nextInt(MAX_COL_DM);
        } while (tableroDM[filaAl][colAl] != LIBRE);
        tableroDM[filaAl][colAl] = DM;
        // OFICIALIZO LAS POSICIONES DE MI DM
        int filaOficialDM = filaAl;
        int columnaOficialDM = colAl;
        // FIN
        for (int i = 0; i < 10; i++) {
            do {
                filaAl = aleat.nextInt(MAX_FIL_DM);
                colAl = aleat.nextInt(MAX_COL_DM);
            } while (tableroDM[filaAl][colAl] != LIBRE);
            tableroDM[filaAl][colAl] = MURO;
        }
        for (int i = 0; i < 7; i++) {
            do {
                filaAl = aleat.nextInt(MAX_FIL_DM);
                colAl = aleat.nextInt(MAX_COL_DM);
            } while (tableroDM[filaAl][colAl] != LIBRE);
            tableroDM[filaAl][colAl] = VADER;
        }
        for (int i = 0; i < 5; i++) {
            do {
                filaAl = aleat.nextInt(MAX_FIL_DM);
                colAl = aleat.nextInt(MAX_COL_DM);
            } while (tableroDM[filaAl][colAl] != LIBRE);
            tableroDM[filaAl][colAl] = POCIMA;
        }

        int vidasYoda = 5;
        int vidasDM = 5;
        Scanner lector = new Scanner(System.in);
        System.out.println("EMPIEZA EL JUEGO!!");

        do {
            if (yodaActive && !dmActive) {

                System.out.println("Yoda tiene: "+ vidasYoda +" vidas");
                for (int fila = 0; fila < MAX_FIL_YODA; fila++) {
                    for (int columna = 0; columna < MAX_COL_YODA; columna++) {
                        System.out.print(tableroYoda[fila][columna] + " ");
                    }
                    System.out.println();
                }
                System.out.println("Tablero Yoda");
                System.out.println("Te mueves en WASD");
                System.out.println("Dime una letra de movimiento !!");
                char mov = lector.next().charAt(0);
                int filaAnteriorYoda = filaOficialYoda;
                boolean cambiarTurno = true;
                int colAnteriorYoda = columnaOficialYoda;
                switch (mov) { // W, A, S o D
                    case 'W':
                        filaOficialYoda = filaOficialYoda - 1;
                        break;
                    case 'A':
                        columnaOficialYoda = columnaOficialYoda - 1;
                        break;
                    case 'S':
                        filaOficialYoda = filaOficialYoda + 1;
                        break;
                    case 'D':
                        columnaOficialYoda = columnaOficialYoda + 1;
                        break;
                    case 'w':
                    case 'a':
                    case 's':
                    case 'd':
                        System.out.println("LA LETRA TIENE QUE IR EN MAYÚSCULA!!!!!");
                        System.out.println("VUELVES A TIRAR");
                        cambiarTurno = false;
                        break;
                    default:
                        System.out.println("MOVIMIENTO NO VÁLIDO!!!!!");
                        System.out.println("VUELVES A TIRAR");
                        cambiarTurno = false;
                        break;
                }
                // Y SI YODA SE SALE DEL TABLERO ??????????????????
                if (filaOficialYoda < 0 ||
                        filaOficialYoda >= MAX_FIL_YODA ||
                        columnaOficialYoda < 0 ||
                        columnaOficialYoda >= MAX_COL_YODA) {
                    System.out.println("EHHHHHHHH!!!!!!!!!!!!");
                    System.out.println("LÍMITE DE TABLERO!!!!!!");
                    System.out.println("VUELVES A TIRAR");
                    cambiarTurno = false;
                    filaOficialYoda = filaAnteriorYoda;
                    columnaOficialYoda = colAnteriorYoda;
                } else {
                    if (tableroYoda[filaOficialYoda][columnaOficialYoda] == MURO) {
                        System.out.println("NO PUEDES PASAR!!!!!");
                        System.out.println("VUELVES A TIRAR");
                        cambiarTurno = false;
                        filaOficialYoda = filaAnteriorYoda;
                        columnaOficialYoda = colAnteriorYoda;
                    } else if (tableroYoda[filaOficialYoda][columnaOficialYoda] == POCIMA) {
                        tableroYoda[filaOficialYoda][columnaOficialYoda] = YODA;
                        tableroYoda[filaAnteriorYoda][colAnteriorYoda] = LIBRE;
                        System.out.println("¡HAS ENCONTRADO UNA PÓCIMA! Acierta la pregunta para ganar una vida:");
                        int numPregunta;
                        do {
                            numPregunta = aleat.nextInt(preguntasYoda.length);
                        } while (usadasYoda[numPregunta]);
                        usadasYoda[numPregunta] = true;
                        System.out.println(preguntasYoda[numPregunta]);
                        String respuestaUsuario = lector.next();
                        if (respuestaUsuario.equalsIgnoreCase(respuestasYoda[numPregunta])) {
                            System.out.println("¡CORRECTO! Ganas una vida");
                            vidasYoda++;
                        } else {
                            System.out.println("INCORRECTO. La respuesta correcta era: " + respuestasYoda[numPregunta]);
                        }
                    } else if (tableroYoda[filaOficialYoda][columnaOficialYoda] == VADER) {
                        tableroYoda[filaOficialYoda][columnaOficialYoda] = YODA;
                        tableroYoda[filaAnteriorYoda][colAnteriorYoda] = LIBRE;
                        System.out.println("TE HA ATACADO DARTH VADER!!!!! Pierdes una vida");
                        vidasYoda--;
                    } else if (tableroYoda[filaOficialYoda][columnaOficialYoda] == LIBRE) {
                        tableroYoda[filaOficialYoda][columnaOficialYoda] = YODA;
                        tableroYoda[filaAnteriorYoda][colAnteriorYoda] = LIBRE;
                    }
                }
                // CAMBIO DE TABLERO (solo si no ha chocado con el límite o un muro)
                if (cambiarTurno) {
                    yodaActive = false;
                    dmActive = true;
                }
            } else {
                System.out.println("DM tiene: " + vidasDM + " vidas");
                for (int fila = 0; fila < MAX_FIL_DM; fila++) {
                    for (int columna = 0; columna < MAX_COL_DM; columna++) {
                        System.out.print(tableroDM[fila][columna] + " ");
                    }
                    System.out.println();
                }
                System.out.println("Tablero DM");
                System.out.println("Te mueves con WASD");
                System.out.println("Dime una letra de movimiento !!");
                char mov = lector.next().charAt(0);
                int filaAnteriorDM = filaOficialDM;
                boolean cambiarTurno = true;
                int colAnteriorDM = columnaOficialDM;
                switch (mov) { // W, A, S o D
                    case 'W':
                        filaOficialDM = filaOficialDM - 1;
                        break;
                    case 'A':
                        columnaOficialDM = columnaOficialDM - 1;
                        break;
                    case 'S':
                        filaOficialDM = filaOficialDM + 1;
                        break;
                    case 'D':
                        columnaOficialDM = columnaOficialDM + 1;
                        break;
                    case 'w':
                    case 'a':
                    case 's':
                    case 'd':
                        System.out.println("LA LETRA TIENE QUE IR EN MAYÚSCULA!!!!!");
                        System.out.println("VUELVES A TIRAR");
                        cambiarTurno = false;
                        break;
                    default:
                        System.out.println("MOVIMIENTO NO VÁLIDO!!!!!");
                        System.out.println("VUELVES A TIRAR");
                        cambiarTurno = false;
                        break;
                }
                // Y SI DM SE SALE DEL TABLERO ??????????????????
                if (filaOficialDM < 0 ||
                        filaOficialDM >= MAX_FIL_DM ||
                        columnaOficialDM < 0 ||
                        columnaOficialDM >= MAX_COL_DM) {
                    System.out.println("EHHHHHHHH!!!!!!!!!!!!");
                    System.out.println("LÍMITE DE TABLERO!!!!!!");
                    System.out.println("VUELVES A TIRAR");
                    cambiarTurno = false;
                    filaOficialDM = filaAnteriorDM;
                    columnaOficialDM = colAnteriorDM;
                } else {
                    if (tableroDM[filaOficialDM][columnaOficialDM] == MURO) {
                        System.out.println("NO PUEDES PASAR!!!!!");
                        System.out.println("VUELVES A TIRAR");
                        cambiarTurno = false;
                        filaOficialDM = filaAnteriorDM;
                        columnaOficialDM = colAnteriorDM;
                    } else if (tableroDM[filaOficialDM][columnaOficialDM] == POCIMA) {
                        tableroDM[filaOficialDM][columnaOficialDM] = DM;
                        tableroDM[filaAnteriorDM][colAnteriorDM] = LIBRE;
                        System.out.println("¡HAS ENCONTRADO UNA PÓCIMA! Acierta la pregunta para ganar una vida:");
                        int numPregunta;
                        do {
                            numPregunta = aleat.nextInt(preguntasDM.length);
                        } while (usadasDM[numPregunta]);
                        usadasDM[numPregunta] = true;
                        System.out.println(preguntasDM[numPregunta]);
                        String respuestaUsuario = lector.next();
                        if (respuestaUsuario.equalsIgnoreCase(respuestasDM[numPregunta])) {
                            System.out.println("¡CORRECTO! Ganas una vida");
                            vidasDM++;
                        } else {
                            System.out.println("INCORRECTO. La respuesta correcta era: " + respuestasDM[numPregunta]);
                        }
                    } else if (tableroDM[filaOficialDM][columnaOficialDM] == VADER) {
                        tableroDM[filaOficialDM][columnaOficialDM] = DM;
                        tableroDM[filaAnteriorDM][colAnteriorDM] = LIBRE;
                        System.out.println("TE HA ATACADO DARTH VADER!!!!! Pierdes una vida");
                        vidasDM--;
                    } else if (tableroDM[filaOficialDM][columnaOficialDM] == LIBRE) {
                        tableroDM[filaOficialDM][columnaOficialDM] = DM;
                        tableroDM[filaAnteriorDM][colAnteriorDM] = LIBRE;
                    }
                }
                // CAMBIO DE TABLERO (solo si no ha chocado con el límite o un muro)
                if (cambiarTurno) {
                    yodaActive = true;
                    dmActive = false;
                }
            }
        } while (vidasYoda > 0 && vidasDM > 0);

        // FIN DEL JUEGO: QUIEN GANA Y SE MUESTRAN LOS DOS TABLEROS
        System.out.println("FIN DEL JUEGO");
        if (vidasYoda == 0) {
            System.out.println("GANA DM!! Yoda se ha quedado sin vidas");
        } else {
            System.out.println("GANA YODA!! DM se ha quedado sin vidas");
        }
        System.out.println("Vidas de Yoda: " + vidasYoda + " | Vidas de DM: " + vidasDM);
        System.out.println("TABLERO YODA");
        for (int fila = 0; fila < MAX_FIL_YODA; fila++) {
            for (int columna = 0; columna < MAX_COL_YODA; columna++) {
                System.out.print(tableroYoda[fila][columna] + " ");
            }
            System.out.println();
        }
        System.out.println("TABLERO DM");
        for (int fila = 0; fila < MAX_FIL_DM; fila++) {
            for (int columna = 0; columna < MAX_COL_DM; columna++) {
                System.out.print(tableroDM[fila][columna] + " ");
            }
            System.out.println();
        }
    }
}