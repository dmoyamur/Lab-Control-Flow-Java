import java.util.Scanner;
import java.util.SimpleTimeZone;

public class LaboratorioControlFlow {
    public static void Supermercado(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el valor total de la compra: ");
        int totalCompra = scanner.nextInt();
        System.out.println("Cuántos productos compró?: ");
        int prodCompra = scanner.nextInt();
        System.out.println("El cliente cuenta con membresía?(Si/No): ");
        String membresia = scanner.next();
        float totalDcto = 0;
        if (membresia.equalsIgnoreCase("Si") && (prodCompra>10)){
            totalDcto =(float)(totalCompra*0.15);
        } else if (membresia.equalsIgnoreCase("Si")){
            totalDcto =(float)(totalCompra*0.1);
        } else if (prodCompra>10){
            totalDcto =(float)(totalCompra*0.05);
        }else{
            totalDcto = 0;
        }
        System.out.println("El valor total de los descuentos es: "+totalDcto);
        System.out.println("El total a pagar es de $"+(totalCompra-totalDcto));
    }

    public static void Veterinaria(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("1. Gato");
        System.out.println("2. Perro");
        System.out.println("3. Ave");
        System.out.println("4. Otro");
        System.out.println("Ingrese el tipo de animal: ");
        int animal = scanner.nextInt();
        System.out.println("Ingrese la edad del animal: ");
        int edad = scanner.nextInt();

        switch(animal){
            case 1:
                System.out.println("El gato requiere un veterinario Felino");
                break;
            case 2:
                System.out.println("El perro requiere un veterinario Canino");
                break;
            case 3:
                System.out.println("El ave requiere un veterinario de Animales Exóticos");
                break;
            case 4:
                System.out.println("Este animal requiere un veterinario General");
                break;
        }
        if ((animal==1 || animal==2)&&(edad>=5)){
            System.out.println("Tu mascota requiere vacunación adicional");
        }
    }

    public static void Parqueadero(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("1. Auto");
        System.out.println("2. Moto");
        System.out.println("3. Bicicleta");
        System.out.println("Ingrese el tipo de vehículo: ");
        int tipoVeh = scanner.nextInt();
        System.out.println("Ingrese la hora de entrada: ");
        int hora = scanner.nextInt();
        int costo = 0;
        float recargo =0;
        switch (tipoVeh){
            case 1:
                costo =5000;
                System.out.println("El costo para auto es de $"+costo);
                break;
            case 2:
                costo = 3000;
                System.out.println("El costo para moto es de $"+costo);
                break;
            case 3:
                costo=1000;
                System.out.println("El costo para bicicleta es de $"+costo);
                break;
            default:
                System.out.println("Opción no válida");
        }
        if (hora > 20){
            recargo =(float)(costo*0.2);
            System.out.println("El costo por recargo es de $"+recargo);
        }
        System.out.println("El total a pagar es de $"+(costo+recargo));
    }

    public static void PromoTiendaRopa(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("1. Camisa $30.000");
        System.out.println("2. Pantalon $50.000");
        System.out.println("3. Chaqueta $80.000");
        System.out.println("Ingrese el producto a comprar: ");
        int producto = scanner.nextInt();
        System.out.println("Ingrese la cantidad: ");
        int cant = scanner.nextInt();
        int subTotal = 0;
        float descuento =0;
        switch (producto){
            case 1:
                subTotal = 30000*cant;
                break;
            case 2:
                subTotal = 50000*cant;
                break;
            case 3:
                subTotal = 80000*cant;
                break;
            default:
                System.out.println("Ingrese una opción válida");
        }
        if (cant>5){
            descuento = (float)(subTotal*0.15);
        } else{
            descuento = 0;
        }
        System.out.println("SubTotal      $"+subTotal);
        System.out.println("-Descuentos   $"+descuento);
        System.out.println("Total a Pagar $"+(subTotal-descuento));
    }
}
