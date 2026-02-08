public class App {
    public static void main(String[] args) throws Exception {
        Capitales capitales = new Capitales();

        System.out.println("Escribe un país y te diré su capital (escribe 'salir' para terminar):");

        while (true) {
            System.out.print("> ");
            String pais = System.console().readLine();

            if (pais.equals("salir")) {
                break;
            }

            if (capitales.conocePais(pais)) {
                System.out.println("La capital de " + Capitales.capitalizar(pais)+ " es " + capitales.getCapital(pais));
            }else{
                System.out.print("No conozco la respuesta ¿cuál es la capital de " + Capitales.capitalizar(pais) + "?: ");
                String nuevaCapital = System.console().readLine().trim();
                capitales.aprendeCapital(pais, nuevaCapital);
                System.out.println("Gracias por enseñarme nuevas capitales.");
            }
        }
    }
}
