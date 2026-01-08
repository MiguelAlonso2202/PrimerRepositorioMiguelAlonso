package cuentas;

public class Main {

    public static void main(String[] args) {
        CCuenta cuenta1 = new CCuenta("Antonio López", "123456789", 2500, 0);
        operativa_cuenta(cuenta1, 695);
    }

    /**
     * Realiza las operaciones de ingreso y retirada sobre la cuenta
     * 
     * @param cuenta1 cuenta bancaria
     * @param cantidad cantidad a ingresar
     */
    public static void operativa_cuenta(CCuenta cuenta1, float cantidad) {
        try {
            cuenta1.retirar(2300);
            System.out.println("Retirada realizada");
        } catch (Exception e) {
            System.out.println("Fallo al retirar");
        }

        try {
            System.out.println("Ingreso en cuenta");
            cuenta1.ingresar(cantidad);
        } catch (Exception e) {
            System.out.println("Fallo al ingresar");
        }
    }
}
