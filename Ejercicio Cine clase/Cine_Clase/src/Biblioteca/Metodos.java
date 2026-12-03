package Biblioteca;

public class Metodos {
    public static void Titulo(){
        System.out.println("=======CINE=======");   

    }
public static double Subtotal(double precio, int cantidad){
    double subtotal= precio*cantidad;
    return subtotal;
    }
public static boolean Descuento(int entradas){
    return entradas >=5;
      }
      
}