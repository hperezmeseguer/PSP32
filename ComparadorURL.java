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

        long sumaURL1 = 0;
        int contenidoURL1 = 0;
        boolean funcionaURL1 = true;
    

        teclado.close();
    }
    
}
