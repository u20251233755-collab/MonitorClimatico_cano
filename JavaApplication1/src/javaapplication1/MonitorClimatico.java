

import java.util.Arrays;
import java.util.Random;



public class MonitorClimatico {
    public static void main(String[] args) {
        int[] semana = generarTemperaturas(15, 35);
        System.out.println("Temperaturas de la semana: " + Arrays.toString(semana));

        System.out.println("Temperatura minima: " + temperaturaMinima(semana));
        System.out.println("Temperatura maxima: " + temperaturaMaxima(semana));
        System.out.println("Temperatura media: " + mediaTemperaturas(semana));
        System.out.println("Desviacion estandar: " + desviacionEstandar(semana));

        System.out.println("¿Hay temperatura 20?: " + hayTemperatura(semana, 20));
        System.out.println("Dia con temperatura 20: " + diaDeTemperatura(semana, 20));

        String[] clasificacion = clasificarTemperaturas(semana);
        System.out.println("Clasificacion: " + Arrays.toString(clasificacion));

        int[] anomalias = detectarAnomalias(semana);
        System.out.println("Anomalias en los dias: " + Arrays.toString(anomalias));

        invertirTemperaturas(semana);
        System.out.println("Temperaturas invertidas: " + Arrays.toString(semana));

        rotarTemperaturasDerecha(semana, 2);
        System.out.println("Rotadas a la derecha 2: " + Arrays.toString(semana));

        rotarTemperaturasIzquierda(semana, 2);
        System.out.println("Rotadas a la izquierda 2: " + Arrays.toString(semana));
    }

    public static int[] generarTemperaturas(int min, int max) {
        Random rand = new Random();
        int[] t = new int[7];
        for (int i = 0; i < t.length; i++) {
            t[i] = rand.nextInt(max - min + 1) + min;
        }
        return t;
    }

    public static int temperaturaMinima(int[] t) {
        int min = t[0];
        for (int i = 1; i < t.length; i++) {
            if (t[i] < min) {
                min = t[i];
            }
        }
        return min;
    }

    public static int temperaturaMaxima(int[] t) {
        int max = t[0];
        for (int i = 1; i < t.length; i++) {
            if (t[i] > max) {
                max = t[i];
            }
        }
        return max;
    }

    public static double mediaTemperaturas(int[] t) {
        int suma = 0;
        for (int i = 0; i < t.length; i++) {
            suma += t[i];
        }
        return (double) suma / t.length;
    }

    public static double desviacionEstandar(int[] t) {
        double media = mediaTemperaturas(t);
        double suma = 0;
        for (int i = 0; i < t.length; i++) {
            suma += Math.pow(t[i] - media, 2);
        }
        return Math.sqrt(suma / t.length);
    }

    public static boolean hayTemperatura(int[] t, int valor) {
        for (int i = 0; i < t.length; i++) {
            if (t[i] == valor) {
                return true;
            }
        }
        return false;
    }

    public static int diaDeTemperatura(int[] t, int valor) {
        for (int i = 0; i < t.length; i++) {
            if (t[i] == valor) {
                return i; // 0 = lunes, 6 = domingo
            }
        }
        return -1;
    }

    public static void invertirTemperaturas(int[] t) {
        for (int i = 0; i < t.length / 2; i++) {
            int temp = t[i];
            t[i] = t[t.length - 1 - i];
            t[t.length - 1 - i] = temp;
        }
    }

    public static void rotarTemperaturasDerecha(int[] t, int n) {
        for (int r = 0; r < n; r++) {
            int ultimo = t[t.length - 1];
            for (int i = t.length - 1; i > 0; i--) {
                t[i] = t[i - 1];
            }
            t[0] = ultimo;
        }
    }

    public static void rotarTemperaturasIzquierda(int[] t, int n) {
        for (int r = 0; r < n; r++) {
            int primero = t[0];
            for (int i = 0; i < t.length - 1; i++) {
                t[i] = t[i + 1];
            }
            t[t.length - 1] = primero;
        }
    }

    public static String[] clasificarTemperaturas(int[] t) {
        String[] etiquetas = new String[t.length];
        for (int i = 0; i < t.length; i++) {
            if (t[i] < 18) {
                etiquetas[i] = "Frío";
            } else if (t[i] <= 25) {
                etiquetas[i] = "Templado";
            } else {
                etiquetas[i] = "Caliente";
            }
        }
        return etiquetas;
    }

    public static int[] detectarAnomalias(int[] t) {
        double media = mediaTemperaturas(t);
        double desv = desviacionEstandar(t);
        double limite = 1.5 * desv;

        int[] dias = new int[t.length];
        int cont = 0;

        for (int i = 0; i < t.length; i++) {
            if (Math.abs(t[i] - media) > limite) {
                dias[cont] = i;
                cont++;
            }
        }
        return Arrays.copyOf(dias, cont);
    }
}
