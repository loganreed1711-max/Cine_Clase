import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc= new Scanner(System.in);
   System.out.println("Su subtotal es: "+ Biblioteca.Metodos.Subtotal(10, 5));
   System.out.println("Tiene descuento: "+ Biblioteca.Metodos.Descuento(5));

    }
}
