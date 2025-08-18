package control;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class TiendaFecher {
    public static String obtenerProductos(String urlApi) {

      StringBuilder resultado = new StringBuilder();

      try {
        URL url =  new URL(urlApi);
        HttpURLConnection consulta = (HttpURLConnection) url.openConnection();
        consulta.setRequestMethod("GET");
        consulta.setConnectTimeout(5000);
        consulta.setReadTimeout(5000);
        consulta.connect();

          } catch (Exception e){
        System.out.println("Error: " + e);
      }
        return resultado.toString();
    }    
}
