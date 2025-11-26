import java.util.Scanner;

public class ValidadorPerfilUsuario {
    public static void validador(){
        Scanner scan = new Scanner(System.in);

        System.out.println("Ingrese nombre usuario: ");
        String nombreUsuario = scan.nextLine();
        System.out.println("Ingrese la edad: ");
        int edad = scan.nextInt();
        scan.nextLine(); //Limpia el buffer
        System.out.println("Ingrese el saldo de la cuenta");
        double saldoCuenta = scan.nextDouble();
        System.out.println("es premium - true/false: ");
        boolean esPremium = scan.nextBoolean();


        boolean  accesoExclusivo = edad >= 18 && esPremium;
        System.out.println("acceso exclusivo: " + accesoExclusivo);
        boolean calificaPromocion = saldoCuenta > 1000 || edad < 25;
        System.out.println("califica promocion " + calificaPromocion);
        boolean perfilIncompleto = saldoCuenta == 0 || nombreUsuario.equals("invitado");
        System.out.println("perfil incompleto " + perfilIncompleto);
        boolean perfilActivoTotal = !perfilIncompleto && accesoExclusivo || calificaPromocion;
        System.out.println("perfil incompleto " + perfilActivoTotal);



    }
}
