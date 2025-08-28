import control.TiendaFecher;
import views.*;

public class Main {
    public static void main(String[] args) {
        
        try {
          
            String urlApi = "https://jsonplaceholder.typicode.com/posts/10";
            String respuesta = TiendaFecher.obtenerProductos(urlApi);
            System.out.println("Respuesta de la API:");
            
            for (int i = 0; i < respuesta.length(); i++) {
                System.out.print(respuesta.charAt(i));
            }
        } catch (Exception e) {
 
        }
 }
}