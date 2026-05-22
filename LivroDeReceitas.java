public class LivroDeReceitas {
    public static void main(String[] args) throws Exception {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        
        System.out.print("Nome da receita: ");
        String nomeReceita = scanner.nextLine();
        java.io.PrintStream arquivo =
               
                new java.io.PrintStream(nomeReceita + ".txt");
        System.setOut(arquivo);
        System.out.println(nomeReceita);
        System.out.println();
        System.out.println("INGREDIENTES:");
        int contadorIngrediente = 1;
        
        while (true) {
            System.err.print("Ingrediente: ");
            String descricao = scanner.nextLine();
            if (descricao.equals("")) {
                break;
            }
            System.err.print("Quantidade: ");
            String quantidade = scanner.nextLine();
            System.out.println(
                contadorIngrediente + ". "
                + descricao + " - "
                + quantidade
            );
            contadorIngrediente++;
        }
        System.out.println();
        System.out.println("MODO DE PREPARO:");
        int passo = 1;
        
        while (true) {
            System.err.print("Passo " + passo + ": ");
            String instrucao = scanner.nextLine();
            if (instrucao.equals("")) {
                break;
            }
            System.out.println(
                passo + ". " + instrucao
            );
            passo++;
        }
    }
}