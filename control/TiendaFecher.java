package control;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class TiendaFecher {
    public static String obtenerProductos(String urlApi) {

      StringBuilder resultado = new StringBuilder();
      HttpURLConnection consulta = null;

      try {
        URL url =  new URL(urlApi);
        consulta = (HttpURLConnection) url.openConnection();
        consulta.setRequestMethod("GET");
        consulta.setConnectTimeout(5000);
        consulta.setReadTimeout(5000);
        consulta.connect();

        int code = consulta.getResponseCode();
        System.out.println(code);
        
        try (BufferedReader br = new BufferedReader(new InputStreamReader(consulta.getInputStream(),
        StandardCharsets.UTF_8))
        ) {
          String linea;
          while ((linea = br.readLine()) != null) {
            resultado.append(linea).append('\n');
          }
        }

          } catch (Exception e){
        System.out.println("Error: " + e);
      } finally{
        if(consulta != null) consulta.disconnect();
      }
        return resultado.toString();
    }    
}
