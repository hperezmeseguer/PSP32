import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.time.Duration;
import java.io.IOException;
import java.util.Scanner;

public class ComparadorURL {

    public static void main(String[] args){

        HttpClient cliente = HttpClient.newHttpClient();

        Scanner teclado = new Scanner(System.in);

        System.out.println("Dame la primera URL:");
        String url1 = teclado.nextLine();

        System.out.println("Dame la segunda URL:");
        String url2 = teclado.nextLine();

        // Almacena el menor tiempo medio de respuesta
        double menorTiempo = 0;

        // Almacena la URL que responde más rápido
        String webMasRapida = "";

        // Indica si no se guardó ningún tiempo
        boolean primerTiempo = true;

        // Almacena el mayor número de caracteres
        int numeroCaracteresMayor = 0;

        // Almacena la URL con mayor contenido
        String contenidoMayor = "";



        // Acumumula los tiempos de las 3 peticiones de la url1
        long sumaURL1 = 0;

        // Almacena el número de caracteres de la url1
        int contenidoURL1 = 0;

        // Indica si la url1 responde
        boolean funcionaURL1 = true;


        try {

            HttpRequest peticion1 = HttpRequest.newBuilder()
                    .uri(URI.create(url1)).timeout(Duration.ofSeconds(3))
                    .GET().build();

            // Repite la petición 3 veces
            for (int i = 0; i < 3; i++){

                // Almacena el momento inicial de la petición
                long tiempoInicial = System.nanoTime();

                HttpResponse<String> respuesta = cliente.send(peticion1, HttpResponse.BodyHandlers.ofString());

                // Almacena el momento final de la petición
                long tiempoFinal = System.nanoTime();

                //Almacena el tiempo que tardó la petición
                sumaURL1 = sumaURL1 + (tiempoFinal - tiempoInicial);

                // Evita calcular el tamaño 3 veces comprobando si es la primera petición
                if (i == 0){

                    contenidoURL1 = respuesta.body().length();
                }
            }

        } catch (HttpTimeoutException e){

            System.out.println("Error: La primera URL no responde. Tiempo agotado");

            funcionaURL1 = false;

        } catch (IOException e){

            System.out.println("La primera URL no responde");

            funcionaURL1 = false;

        } catch (InterruptedException e){

            System.out.println("Petición interrumpida");

            funcionaURL1 = false;

        } catch (IllegalArgumentException e){

            System.out.println("La primera URL no es válida");

            funcionaURL1 = false;
        }

        // Comprueba si la url1 respondió
        if (funcionaURL1){

            // Calcula el tiempo medio en milisegundos
            double tiempoURL1 = sumaURL1 / 3.0 / 1000000;

            System.out.println("Primera URL: " + contenidoURL1 + " caracteres");
            System.out.println("Tiempo medio: " + tiempoURL1 + " ms");

            // Comprueba si es la primera web o si tiene menor tiempo
            if (primerTiempo || tiempoURL1 < menorTiempo){

                // Actualiza el menor tiempo de respuesta
                menorTiempo = tiempoURL1;

                // Guarda la url que respondió más rápido
                webMasRapida = url1;

                // Indica que ya se guardó un tiempo
                primerTiempo = false;
            }

            // Comprueba si tiene más caracteres que la web anterior
            if (contenidoURL1 > numeroCaracteresMayor){

                // Actualiza el mator número de caracteres
                numeroCaracteresMayor = contenidoURL1;

                // Guarda la url con más contenido
                contenidoMayor = url1;
            }
        }


        long sumaURL2 = 0;
        int contenidoURL2 = 0;
        boolean funcionaURL2 = true;

        try {

            HttpRequest peticion2 = HttpRequest.newBuilder()
                    .uri(URI.create(url2)).timeout(Duration.ofSeconds(3))
                    .GET().build();

            for (int i = 0; i < 3; i++){

                long tiempoInicial = System.nanoTime();

                HttpResponse<String> respuesta = cliente.send(peticion2, HttpResponse.BodyHandlers.ofString());

                long tiempoFinal = System.nanoTime();

                sumaURL2 = sumaURL2 + (tiempoFinal - tiempoInicial);

                if (i == 0){

                    contenidoURL2 = respuesta.body().length();
                }
            }

        } catch (HttpTimeoutException e){

            System.out.println("Error: La segunda URL no responde. Tiempo agotado");

            funcionaURL2 = false;

        } catch (IOException e){

            System.out.println("La segunda URL no responde");

            funcionaURL2 = false;

        } catch (InterruptedException e){

            System.out.println("Petición interrumpida");
            funcionaURL2 = false;

        } catch (IllegalArgumentException e){

            System.out.println("La segunda URL no es válida");
            funcionaURL2 = false;
        }

        if (funcionaURL2){

            double tiempoURL2 = sumaURL2 / 3.0 / 1000000;

            System.out.println("Primera URL: " + contenidoURL2 + " caracteres");
            System.out.println("Tiempo medio: " + tiempoURL2 + " ms");

            if (primerTiempo || tiempoURL2 < menorTiempo){

                menorTiempo = tiempoURL2;

                webMasRapida = url2;

                primerTiempo = false;
            }

            if (contenidoURL2 > numeroCaracteresMayor){

                numeroCaracteresMayor = contenidoURL2;

                contenidoMayor = url2;
            }
        }

        // Comprueba si al menos una web respondió
        if (!webMasRapida.isEmpty()) {

            System.out.println("La web más rápida es: " + webMasRapida
                    + " con una media de " + menorTiempo + " ms");

            System.out.println("La web con más contenido es: " + contenidoMayor
                    + " con " + numeroCaracteresMayor + " caracteres");

        } else {

            System.out.println("Ninguna URL responde");
        }

        teclado.close();
    }
    
}
