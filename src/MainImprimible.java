public class MainImprimible {
    public static void main(String[] args) {
        Libro L1 = new Libro("La perla negra","Jack sparrow");
        CuentaBancaria cb1 = new CuentaBancaria("Pepe",2300);

        L1.imprimir();
        System.out.println("========================================");
        cb1.imprimir();
    }
}