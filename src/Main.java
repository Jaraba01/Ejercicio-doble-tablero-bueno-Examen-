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




/*
// =====================================================================
// FUNCIONALIDADES NUEVAS - adaptadas a tu tablero de YODA y DM
// Todo usa tus mismos nombres: tableroYoda, filaOficialYoda,
// columnaOficialYoda, filaAnteriorYoda, colAnteriorYoda, MAX_FIL_YODA,
// MAX_COL_YODA, LIBRE, MURO, VADER, POCIMA, YODA, aleat, lector,
// vidasYoda, cambiarTurno, mov...
// Lo pongo para YODA. Para DM es igual cambiando "Yoda" por "DM".
// =====================================================================

// --- CONSTANTES NUEVAS (ponerlas junto a las tuyas, al principio del main) ---
// OJO: MURO ya es 'M', así que la meta no puede ser 'M'
char META = 'X';
char LLAVE = 'K';
char BOMBA = 'B';
char TP = 'T';
char VIDA = 'H';
char NIEBLA = 'N';
char POCIMA_LOCA = 'O';
char SUPERSALTO = 'U';

void main() {
}


// 1. Al llegar al final del tablero, aparecer en el otro lado del tablero en vez de aparecer LIMITE DEL TABLERO
// (sustituye a tu if de "LÍMITE DE TABLERO", justo después del switch)
filaOficialYoda = (filaOficialYoda + MAX_FIL_YODA) % MAX_FIL_YODA;
columnaOficialYoda = (columnaOficialYoda + MAX_COL_YODA) % MAX_COL_YODA;


// 2. Puedes elegir la cantidad de casillas que se puede mover el jugador en cualquier dirección
// (después de leer mov)
System.out.println("¿Cuántas casillas te quieres mover?");
int casillas = lector.nextInt();
switch (mov) {
        case 'W': filaOficialYoda = filaOficialYoda - casillas; break;
        case 'A': columnaOficialYoda = columnaOficialYoda - casillas; break;
        case 'S': filaOficialYoda = filaOficialYoda + casillas; break;
        case 'D': columnaOficialYoda = columnaOficialYoda + casillas; break;
        }


// 3. Rellenar el tablero de objetos
// (igual que tus bucles de MURO, VADER y POCIMA; uno por cada objeto nuevo)
        for (int i = 0; i < 3; i++) {
        do {
filaAl = aleat.nextInt(MAX_FIL_YODA);
colAl = aleat.nextInt(MAX_COL_YODA);
    } while (tableroYoda[filaAl][colAl] != LIBRE);
tableroYoda[filaAl][colAl] = LLAVE;      // cambiar LLAVE por BOMBA, VIDA, TP...
}


// 4. En mitad de la partida que los elementos cambien de posición
int turnos = 0;            // antes del do-while
final int MITAD = 20;
// ...dentro de tu "if (cambiarTurno)":
turnos++;
        if (turnos == MITAD) {
        int numVaders = 0, numPocimas = 0;
// quito los Vader y las pócimas contándolos
    for (int i = 0; i < MAX_FIL_YODA; i++) {
        for (int j = 0; j < MAX_COL_YODA; j++) {
        if (tableroYoda[i][j] == VADER) { numVaders++; tableroYoda[i][j] = LIBRE; }
        if (tableroYoda[i][j] == POCIMA) { numPocimas++; tableroYoda[i][j] = LIBRE; }
        }
        }
        // los vuelvo a poner en sitios aleatorios
        for (int i = 0; i < numVaders; i++) {
        do {
filaAl = aleat.nextInt(MAX_FIL_YODA);
colAl = aleat.nextInt(MAX_COL_YODA);
        } while (tableroYoda[filaAl][colAl] != LIBRE);
tableroYoda[filaAl][colAl] = VADER;
    }
            for (int i = 0; i < numPocimas; i++) {
        do {
filaAl = aleat.nextInt(MAX_FIL_YODA);
colAl = aleat.nextInt(MAX_COL_YODA);
        } while (tableroYoda[filaAl][colAl] != LIBRE);
tableroYoda[filaAl][colAl] = POCIMA;
    }
            System.out.println("¡MITAD DE LA PARTIDA! Los elementos han cambiado de sitio");
}


// 5. Movimientos en diagonal con las teclas QEZX
// (casos nuevos dentro de tu switch (mov))
        case 'Q':   // arriba-izquierda
filaOficialYoda = filaOficialYoda - 1;
columnaOficialYoda = columnaOficialYoda - 1;
        break;
        case 'E':   // arriba-derecha
filaOficialYoda = filaOficialYoda - 1;
columnaOficialYoda = columnaOficialYoda + 1;
        break;
        case 'Z':   // abajo-izquierda
filaOficialYoda = filaOficialYoda + 1;
columnaOficialYoda = columnaOficialYoda - 1;
        break;
        case 'X':   // abajo-derecha
filaOficialYoda = filaOficialYoda + 1;
columnaOficialYoda = columnaOficialYoda + 1;
        break;


// 6. Poder saltar por encima de los muros
// (sustituye a tu "if (tableroYoda[...] == MURO)")
        if (tableroYoda[filaOficialYoda][columnaOficialYoda] == MURO) {
int df = filaOficialYoda - filaAnteriorYoda;      // dirección en la que iba
int dc = columnaOficialYoda - colAnteriorYoda;
filaOficialYoda = filaOficialYoda + df;           // una casilla más allá del muro
columnaOficialYoda = columnaOficialYoda + dc;
    if (filaOficialYoda < 0 || filaOficialYoda >= MAX_FIL_YODA ||
columnaOficialYoda < 0 || columnaOficialYoda >= MAX_COL_YODA ||
tableroYoda[filaOficialYoda][columnaOficialYoda] == MURO) {
        System.out.println("NO PUEDES SALTAR ESE MURO");
cambiarTurno = false;
filaOficialYoda = filaAnteriorYoda;
columnaOficialYoda = colAnteriorYoda;
    } else {
            System.out.println("¡HAS SALTADO EL MURO!");
tableroYoda[filaOficialYoda][columnaOficialYoda] = YODA;
tableroYoda[filaAnteriorYoda][colAnteriorYoda] = LIBRE;
    }
            }


// 7. Al llegar al final del tablero hay una meta y se finaliza el juego
// (al crear el tablero, después de llenarlo de LIBRE)
tableroYoda[MAX_FIL_YODA - 1][MAX_COL_YODA - 1] = META;
boolean finJuego = false;          // antes del do-while
// ...nuevo else if junto a los de POCIMA y VADER:
} else if (tableroYoda[filaOficialYoda][columnaOficialYoda] == META) {
tableroYoda[filaOficialYoda][columnaOficialYoda] = YODA;
tableroYoda[filaAnteriorYoda][colAnteriorYoda] = LIBRE;
    System.out.println("¡YODA HA LLEGADO A LA META!");
finJuego = true;
        }
// ...y cambiar la condición del do-while:
        } while (vidasYoda > 0 && vidasDM > 0 && !finJuego);


// 8. Un objeto que nuble el tablero durante tres movimientos
int nieblaYoda = 0;                // antes del do-while
// ...nuevo else if:
} else if (tableroYoda[filaOficialYoda][columnaOficialYoda] == NIEBLA) {
tableroYoda[filaOficialYoda][columnaOficialYoda] = YODA;
tableroYoda[filaAnteriorYoda][colAnteriorYoda] = LIBRE;
    System.out.println("¡NIEBLA! No verás el tablero durante 3 movimientos");
nieblaYoda = 3;
        }
// ...cambiar tu bucle de mostrar el tablero de Yoda por este:
        for (int fila = 0; fila < MAX_FIL_YODA; fila++) {
        for (int columna = 0; columna < MAX_COL_YODA; columna++) {
        if (nieblaYoda > 0 && tableroYoda[fila][columna] != YODA) {
        System.out.print("? ");
        } else {
                System.out.print(tableroYoda[fila][columna] + " ");
        }
                }
                System.out.println();
}
        if (nieblaYoda > 0) nieblaYoda--;


// 9. Poder saltarte una casilla con dos teclas juntas, como por ejemplo S+S que te salte 2 seguidas y tenga un cooldown de saltos
int cooldownYoda = 0;              // antes del do-while
// ...cambiar "char mov = lector.next().charAt(0);" por:
String orden = lector.next();
char mov = orden.charAt(0);
int pasos = 1;
if (orden.length() == 2 && orden.charAt(0) == orden.charAt(1)) {   // SS, WW, AA, DD
        if (cooldownYoda > 0) {
        System.out.println("SALTO EN RECARGA. Te quedan " + cooldownYoda + " turnos");
    } else {
pasos = 2;
cooldownYoda = 3;
        }
        }
// ...en el switch usar pasos en vez de 1:
        case 'W': filaOficialYoda = filaOficialYoda - pasos; break;
        case 'A': columnaOficialYoda = columnaOficialYoda - pasos; break;
        case 'S': filaOficialYoda = filaOficialYoda + pasos; break;
        case 'D': columnaOficialYoda = columnaOficialYoda + pasos; break;
// ...al final del turno de Yoda:
        if (cooldownYoda > 0) cooldownYoda--;


// 10. Moverse en diagonal, saltándose las pócimas y vaders pero sin saltarse muros
// (después del switch, si mov es Q, E, Z o X)
        if (mov == 'Q' || mov == 'E' || mov == 'Z' || mov == 'X') {
int df = filaOficialYoda - filaAnteriorYoda;
int dc = columnaOficialYoda - colAnteriorYoda;
    while (filaOficialYoda >= 0 && filaOficialYoda < MAX_FIL_YODA &&
columnaOficialYoda >= 0 && columnaOficialYoda < MAX_COL_YODA &&
        (tableroYoda[filaOficialYoda][columnaOficialYoda] == POCIMA ||
tableroYoda[filaOficialYoda][columnaOficialYoda] == VADER)) {
filaOficialYoda = filaOficialYoda + df;      // se la salta
columnaOficialYoda = columnaOficialYoda + dc;
    }
            // si cae en un MURO, tu if de MURO ya lo para
            }


// 11. Botón de ataque al enemigo
// (caso nuevo en el switch: F ataca a los Vader de alrededor)
            case 'F':
boolean hayVader = false;
    for (int i = filaOficialYoda - 1; i <= filaOficialYoda + 1; i++) {
        for (int j = columnaOficialYoda - 1; j <= columnaOficialYoda + 1; j++) {
        if (i >= 0 && i < MAX_FIL_YODA && j >= 0 && j < MAX_COL_YODA &&
tableroYoda[i][j] == VADER) {
tableroYoda[i][j] = LIBRE;
hayVader = true;
        System.out.println("¡HAS DERROTADO A UN VADER!");
            }
                    }
                    }
                    if (!hayVader) System.out.println("NO HAY NINGÚN VADER CERCA");
    break;


// 12. Hacer una funcion para mover el jugador por el tablero
// (fuera del main; sirve para los DOS tableros)
static boolean mover(char[][] tablero, int filaAnt, int colAnt,
                     int filaNueva, int colNueva, char personaje) {
    if (filaNueva < 0 || filaNueva >= tablero.length ||
            colNueva < 0 || colNueva >= tablero[0].length) {
        System.out.println("LÍMITE DE TABLERO!!!!!!");
        return false;
    }
    if (tablero[filaNueva][colNueva] == 'M') {      // MURO
        System.out.println("NO PUEDES PASAR!!!!!");
        return false;
    }
    tablero[filaNueva][colNueva] = personaje;
    tablero[filaAnt][colAnt] = 'L';                 // LIBRE
    return true;
}
// ...uso: if (!mover(tableroYoda, filaAnteriorYoda, colAnteriorYoda,
//                    filaOficialYoda, columnaOficialYoda, YODA)) { volver atrás }


// 13. Saltar dos casillas en ambos tablero (horizontal y vertical)
// (casos nuevos en el switch de YODA: I J K L saltan 2)
case 'I': filaOficialYoda = filaOficialYoda - 2; break;        // arriba
        case 'K': filaOficialYoda = filaOficialYoda + 2; break;        // abajo
        case 'J': columnaOficialYoda = columnaOficialYoda - 2; break;  // izquierda
        case 'L': columnaOficialYoda = columnaOficialYoda + 2; break;  // derecha
// ...y los mismos en el switch de DM:
        case 'I': filaOficialDM = filaOficialDM - 2; break;
        case 'K': filaOficialDM = filaOficialDM + 2; break;
        case 'J': columnaOficialDM = columnaOficialDM - 2; break;
        case 'L': columnaOficialDM = columnaOficialDM + 2; break;


        // 14. Al pulsar espacio, que puedas saltar un muro, saltará a la otra parte del muro
// OJO: lector.next() se salta los espacios, hay que leer con nextLine()
        int ultimaDfYoda = 0, ultimaDcYoda = 1;     // antes del do-while (última dirección)
String linea = lector.nextLine();
if (linea.equals(" ")) {
int muroF = filaOficialYoda + ultimaDfYoda;
int muroC = columnaOficialYoda + ultimaDcYoda;
int destF = filaOficialYoda + ultimaDfYoda * 2;
int destC = columnaOficialYoda + ultimaDcYoda * 2;
    if (destF >= 0 && destF < MAX_FIL_YODA && destC >= 0 && destC < MAX_COL_YODA &&
tableroYoda[muroF][muroC] == MURO && tableroYoda[destF][destC] != MURO) {
tableroYoda[filaOficialYoda][columnaOficialYoda] = LIBRE;
filaOficialYoda = destF;
columnaOficialYoda = destC;
tableroYoda[filaOficialYoda][columnaOficialYoda] = YODA;
        System.out.println("¡HAS SALTADO EL MURO!");
    }
            }
// ...en cada case del switch guardar la dirección, por ejemplo en 'W':
// ultimaDfYoda = -1; ultimaDcYoda = 0;


// 15. Poder eliminar un máximo de 3 muros con cohetes
int cohetesYoda = 3;               // antes del do-while
// ...caso nuevo en el switch:
case 'C':
        System.out.println("¿Hacia dónde lanzas el cohete? (W A S D)");
char dir = lector.next().charAt(0);
        int cf = filaOficialYoda, cc = columnaOficialYoda;
    if (dir == 'W') cf--;
        if (dir == 'S') cf++;
        if (dir == 'A') cc--;
        if (dir == 'D') cc++;
        if (cohetesYoda == 0) {
        System.out.println("NO TE QUEDAN COHETES");
    } else if (cf >= 0 && cf < MAX_FIL_YODA && cc >= 0 && cc < MAX_COL_YODA &&
tableroYoda[cf][cc] == MURO) {
tableroYoda[cf][cc] = LIBRE;
cohetesYoda--;
        System.out.println("¡MURO DESTRUIDO! Te quedan " + cohetesYoda + " cohetes");
    } else {
            System.out.println("AHÍ NO HAY MURO");
    }
            break;


// 16. Teletransportar al personaje al llegar a una casilla aleatoria por el tablero. Hay 2 casillas iguales de TP repartidas aleatoriamente por el tablero
// (al crear el tablero: poner 2 TP con el bucle de la funcionalidad 3)
// ...nuevo else if:
            } else if (tableroYoda[filaOficialYoda][columnaOficialYoda] == TP) {
        int otraF = -1, otraC = -1;
    for (int i = 0; i < MAX_FIL_YODA; i++) {
        for (int j = 0; j < MAX_COL_YODA; j++) {
        if (tableroYoda[i][j] == TP && (i != filaOficialYoda || j != columnaOficialYoda)) {
otraF = i;
otraC = j;
            }
                    }
                    }
tableroYoda[filaAnteriorYoda][colAnteriorYoda] = LIBRE;
filaOficialYoda = otraF;                 // aparece en la otra TP
columnaOficialYoda = otraC;
tableroYoda[filaOficialYoda][columnaOficialYoda] = YODA;
    System.out.println("¡TELETRANSPORTE!");
}


// 17. poner poción que haga que el personaje se mueva sin hacer caso al codigo
int locoYoda = 0;                  // antes del do-while
// ...nuevo else if:
} else if (tableroYoda[filaOficialYoda][columnaOficialYoda] == POCIMA_LOCA) {
tableroYoda[filaOficialYoda][columnaOficialYoda] = YODA;
tableroYoda[filaAnteriorYoda][colAnteriorYoda] = LIBRE;
    System.out.println("¡PÓCIMA LOCA! Durante 3 turnos te moverás al azar");
locoYoda = 3;
        }
// ...justo después de leer mov:
        if (locoYoda > 0) {
char[] direcciones = {'W', 'A', 'S', 'D'};
mov = direcciones[aleat.nextInt(4)];     // ignora lo que ha pulsado
        System.out.println("La pócima te mueve hacia " + mov);
locoYoda--;
        }


// 18. Poder elegir uno entre tres objetos al inicio de la partida
// (antes del do-while)
        System.out.println("YODA, elige un objeto: 1. Dos vidas extra  2. Tres cohetes  3. Una llave");
int opcion = lector.nextInt();
switch (opcion) {
        case 1: vidasYoda = vidasYoda + 2; break;
        case 2: cohetesYoda = cohetesYoda + 3; break;
        case 3: llavesYoda++; break;
        }


// 19. Que los Vader se muevan tambien por el tablero de manera aleatoria con un rango de una casilla
// (al final del turno de Yoda)
boolean[][] movido = new boolean[MAX_FIL_YODA][MAX_COL_YODA];
for (int i = 0; i < MAX_FIL_YODA; i++) {
        for (int j = 0; j < MAX_COL_YODA; j++) {
        if (tableroYoda[i][j] == VADER && !movido[i][j]) {
int nf = i + aleat.nextInt(3) - 1;    // -1, 0 o +1
int nc = j + aleat.nextInt(3) - 1;
            if (nf >= 0 && nf < MAX_FIL_YODA && nc >= 0 && nc < MAX_COL_YODA &&
tableroYoda[nf][nc] == LIBRE) {
tableroYoda[i][j] = LIBRE;
tableroYoda[nf][nc] = VADER;
movido[nf][nc] = true;           // para no moverlo dos veces
        }
        }
        }
        }


// 20. Casillas que al caer te den una vida extra
        } else if (tableroYoda[filaOficialYoda][columnaOficialYoda] == VIDA) {
tableroYoda[filaOficialYoda][columnaOficialYoda] = YODA;
tableroYoda[filaAnteriorYoda][colAnteriorYoda] = LIBRE;
    System.out.println("¡VIDA EXTRA!");
vidasYoda++;
        }


// 21. Poner bombas en ambos tableros que cuando pases encima imprima el boom y reste una vida
// (al crear los tableros: bombas en los DOS)
        for (int i = 0; i < 3; i++) {
        do {
filaAl = aleat.nextInt(MAX_FIL_YODA);
colAl = aleat.nextInt(MAX_COL_YODA);
    } while (tableroYoda[filaAl][colAl] != LIBRE);
tableroYoda[filaAl][colAl] = BOMBA;

    do {
filaAl = aleat.nextInt(MAX_FIL_DM);
colAl = aleat.nextInt(MAX_COL_DM);
    } while (tableroDM[filaAl][colAl] != LIBRE);
tableroDM[filaAl][colAl] = BOMBA;
}
// ...else if en el turno de YODA:
        } else if (tableroYoda[filaOficialYoda][columnaOficialYoda] == BOMBA) {
tableroYoda[filaOficialYoda][columnaOficialYoda] = YODA;
tableroYoda[filaAnteriorYoda][colAnteriorYoda] = LIBRE;
    System.out.println("¡¡¡BOOM!!! Pierdes una vida");
vidasYoda--;
        }
// ...else if en el turno de DM:
        } else if (tableroDM[filaOficialDM][columnaOficialDM] == BOMBA) {
tableroDM[filaOficialDM][columnaOficialDM] = DM;
tableroDM[filaAnteriorDM][colAnteriorDM] = LIBRE;
    System.out.println("¡¡¡BOOM!!! Pierdes una vida");
vidasDM--;
        }


// 22. Atacar al enemigo, posibilidad de apostar en la ruleta, si ganas haces doble de daño, si pierdes te hacen el doble de daño
// (caso nuevo en el switch)
        case 'R':
        System.out.println("RULETA: ¿Rojo (R) o Negro (N)?");
char apuesta = lector.next().charAt(0);
char resultado;
    if (aleat.nextBoolean()) resultado = 'R';
        else resultado = 'N';
        if (apuesta == resultado) {
// doble de daño: elimina hasta 2 Vader de alrededor
int eliminados = 0;
        for (int i = filaOficialYoda - 1; i <= filaOficialYoda + 1; i++) {
        for (int j = columnaOficialYoda - 1; j <= columnaOficialYoda + 1; j++) {
        if (eliminados < 2 && i >= 0 && i < MAX_FIL_YODA && j >= 0 && j < MAX_COL_YODA &&
tableroYoda[i][j] == VADER) {
tableroYoda[i][j] = LIBRE;
eliminados++;
        }
        }
        }
        System.out.println("¡HAS GANADO! Eliminas " + eliminados + " Vader");
    } else {
vidasYoda = vidasYoda - 2;          // un Vader quita 1, aquí el doble
        System.out.println("HAS PERDIDO. Pierdes 2 vidas");
    }
            break;


// 23. Casillas aleatorias ocultas que te teletransportan a una posición aleatoria al pisarlas
boolean[][] ocultaYoda = new boolean[MAX_FIL_YODA][MAX_COL_YODA];   // al crear el tablero
for (int i = 0; i < 3; i++) {
        do {
filaAl = aleat.nextInt(MAX_FIL_YODA);
colAl = aleat.nextInt(MAX_COL_YODA);
    } while (tableroYoda[filaAl][colAl] != LIBRE || ocultaYoda[filaAl][colAl]);
ocultaYoda[filaAl][colAl] = true;       // en el tablero se sigue viendo L
        }
// ...dentro de tu "else if (... == LIBRE)", después de mover a Yoda:
        if (ocultaYoda[filaOficialYoda][columnaOficialYoda]) {
tableroYoda[filaOficialYoda][columnaOficialYoda] = LIBRE;
    do {
filaAl = aleat.nextInt(MAX_FIL_YODA);
colAl = aleat.nextInt(MAX_COL_YODA);
    } while (tableroYoda[filaAl][colAl] != LIBRE);
filaOficialYoda = filaAl;
columnaOficialYoda = colAl;
tableroYoda[filaOficialYoda][columnaOficialYoda] = YODA;
    System.out.println("¡CASILLA OCULTA! Te ha teletransportado");
}


// 24. Necesitar 3 objetos (una llave por ejemplo) para desbloquear la meta, y si no tienes los 3 objetos, no tener acceso a la meta para ganar
int llavesYoda = 0;                // antes del do-while
// ...else if para coger llaves:
} else if (tableroYoda[filaOficialYoda][columnaOficialYoda] == LLAVE) {
tableroYoda[filaOficialYoda][columnaOficialYoda] = YODA;
tableroYoda[filaAnteriorYoda][colAnteriorYoda] = LIBRE;
llavesYoda++;
        System.out.println("¡LLAVE! Tienes " + llavesYoda + "/3");
}
// ...cambiar el else if de META (funcionalidad 7) por:
        } else if (tableroYoda[filaOficialYoda][columnaOficialYoda] == META) {
        if (llavesYoda < 3) {
        System.out.println("META BLOQUEADA. Necesitas 3 llaves y tienes " + llavesYoda);
cambiarTurno = false;
filaOficialYoda = filaAnteriorYoda;       // vuelve atrás como con el MURO
columnaOficialYoda = colAnteriorYoda;
    } else {
tableroYoda[filaOficialYoda][columnaOficialYoda] = YODA;
tableroYoda[filaAnteriorYoda][colAnteriorYoda] = LIBRE;
        System.out.println("¡YODA HA LLEGADO A LA META!");
finJuego = true;
        }
        }


// 25. Un objeto que al caer te de salto doble o triple de casilla
int saltoYoda = 1;                 // antes del do-while
// ...else if:
} else if (tableroYoda[filaOficialYoda][columnaOficialYoda] == SUPERSALTO) {
tableroYoda[filaOficialYoda][columnaOficialYoda] = YODA;
tableroYoda[filaAnteriorYoda][colAnteriorYoda] = LIBRE;
saltoYoda = 2 + aleat.nextInt(2);          // 2 o 3
    System.out.println("¡SUPERSALTO! Tu próximo movimiento será de " + saltoYoda + " casillas");
}
// ...en el switch usar saltoYoda y luego volver a 1:
        case 'W': filaOficialYoda = filaOficialYoda - saltoYoda; saltoYoda = 1; break;
        case 'A': columnaOficialYoda = columnaOficialYoda - saltoYoda; saltoYoda = 1; break;
        case 'S': filaOficialYoda = filaOficialYoda + saltoYoda; saltoYoda = 1; break;
        case 'D': columnaOficialYoda = columnaOficialYoda + saltoYoda; saltoYoda = 1; break;


// 26. Al chocar con un muro, salta una pregunta si acierta movimiento libre, sino -3 vidas
// (sustituye a tu "if (... == MURO)"; usa tus mismas preguntas de Yoda)
        if (tableroYoda[filaOficialYoda][columnaOficialYoda] == MURO) {
        System.out.println("¡TE HAS CHOCADO CON UN MURO! Responde:");
int numPregunta;
    do {
numPregunta = aleat.nextInt(preguntasYoda.length);
    } while (usadasYoda[numPregunta]);
usadasYoda[numPregunta] = true;
        System.out.println(preguntasYoda[numPregunta]);
String respuestaUsuario = lector.next();
    if (respuestaUsuario.equalsIgnoreCase(respuestasYoda[numPregunta])) {
        // movimiento libre: Yoda atraviesa el muro
        System.out.println("¡CORRECTO! Movimiento libre, atraviesas el muro");
tableroYoda[filaOficialYoda][columnaOficialYoda] = YODA;
tableroYoda[filaAnteriorYoda][colAnteriorYoda] = LIBRE;
    } else {
            System.out.println("INCORRECTO. Pierdes 3 vidas");
vidasYoda = vidasYoda - 3;
filaOficialYoda = filaAnteriorYoda;
columnaOficialYoda = colAnteriorYoda;
    }
            }*/