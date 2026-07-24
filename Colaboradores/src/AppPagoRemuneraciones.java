import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class AppPagoRemuneraciones {
    public static void main(String[] args) throws Exception {
        //es para imprimir el sueldo con formato de $
        NumberFormat formateador = NumberFormat.getCurrencyInstance(Locale.of("es", "CL"));
        int opcion = 0;
        Scanner scanner = new Scanner (System.in);
        //Genero una coleccion de objetos de la lista colaborador
        //List<Colaborador> colaboradores = new ArrayList<>();
        List<IRemunerable> ListaAPagar = new ArrayList<>();

        
        IRemunerable contratado = new ColaboradorContratado(1, "Juan Martinez", 23, 500000);
        IRemunerable contratado2 = new ColaboradorContratado(2, "Marcela Diaz ", 30, 650000);
        IRemunerable conBoleta = new ColaboradorAHonorarios(2, "Marcelo Espinoza", 5420, 20);
        IRemunerable proveedor = new Proveedor("Oxxo", 50010, 135000);
        
        //Se añade a la lista cada colaborador
        
        ListaAPagar.add(contratado);
        ListaAPagar.add(contratado2);
        ListaAPagar.add(conBoleta);
        ListaAPagar.add(proveedor);
        
        
        do{
            System.out.println("::Menú::");
            System.out.println("1.- Imprimir nómina de pago mensual de colaboradores");
            System.out.println("0.- Salir");
            opcion = scanner.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Nómina de pago Mensual");
                    for (IRemunerable unRemunerable : ListaAPagar) {
                        System.out.println("Sueldo de " + unRemunerable.getNombre() + " "
                        + formateador.format((unRemunerable.calcularRemuneracion())));
                    }
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;    
        }

        } while (opcion !=0);
        scanner.close();

    }
}
