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

        double menorTiempo = 0;
        String webMasRapida = "";
        boolean primerTiempo = true;
        int numeroCaracteresMayor = 0;
        String contenidoMayor = "";

        long sumaURL1 = 0;
        int contenidoURL1 = 0;
        boolean funcionaURL1 = true;


        try {

            HttpRequest peticion1 = HttpRequest.newBuilder()
                    .uri(URI.create(url1)).timeout(Duration.ofSeconds(3))
                    .GET().build();

            for (int i = 0; i < 3; i++){

                long tiempoInicial = System.nanoTime();

                HttpResponse<String> respuesta = cliente.send(peticion1, HttpResponse.BodyHandlers.ofString());

                long tiempoFinal = System.nanoTime();

                sumaURL1 = sumaURL1 + (tiempoFinal - tiempoInicial);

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

        if (funcionaURL1){

            double tiempoURL1 = sumaURL1 / 3.0 / 1000000;

            System.out.println("Primera URL: " + contenidoURL1 + " caracteres");
            System.out.println("Tiempo medio: " + tiempoURL1 + " ms");

            if (primerTiempo || tiempoURL1 < menorTiempo){

                menorTiempo = tiempoURL1;

                webMasRapida = url1;

                primerTiempo = false;
            }

            if (contenidoURL1 > numeroCaracteresMayor){

                numeroCaracteresMayor = contenidoURL1;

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
