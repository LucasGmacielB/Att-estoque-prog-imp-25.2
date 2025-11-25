import java.util.Scanner;

public class Main{
    static Scanner input = new Scanner(System.in);
    static int limite = 1000;
    public static void main(String[] args){
        Produtos[] p1 = new Produtos[limite];

        int escolha, qtdProdutos = 0;
        do{
            System.out.println("1. Cadastrar produto");
            System.out.println("2. Listar produtos");
            System.out.println("3. Filtrar por categoria");
            System.out.println("4. Ordenar produtos por preço");
            System.out.println("5. Remover elemento");
            System.out.println("6. Atualizar preço");
            System.out.println("7. Listar subtotal por categoria");
            System.out.println("0. Sair");

            System.out.print("Escolha uma opção: ");
            escolha = input.nextInt();

            switch (escolha) {
                case 1:
                    qtdProdutos = cadastrar(p1, qtdProdutos);
                    break;

                case 2:
                    listar(p1, qtdProdutos);
                    break;

                case 3:
                    filtroCategoria(p1, qtdProdutos);
                    break;

                case 4:
                    ordenarPreco(p1, qtdProdutos);
                    break;

                case 5:
                    qtdProdutos = remover(p1, qtdProdutos);
                    break;

                case 6:
                    atualizarPreco(p1, qtdProdutos);
                    break;

                case 7:
                    listarSubtotalCategoria(p1, qtdProdutos);
                    break;

                case 0:
                    System.out.println("Obrigado por utilizar o sitema.");
                    break;

                default:
                    System.out.println("------Você digitou um número inválido------");
                    break;
            }
        } while(escolha != 0);
    }
    static int buscarNome(Produtos[] v, int tam, String nome){
        for(int i = 0; i < tam; i++){
            if(v[i].nome.equalsIgnoreCase(nome)){
                return i;
            }
        }
        return -1;
    }

    static int cadastrar(Produtos[] v, int tam){
        v[tam] = new Produtos();
        input.nextLine();
        System.out.print("Digite o nome do produto: ");
        String nome = input.nextLine();
        if (buscarNome(v, tam, nome) != -1) {
            System.out.println("Produto já cadastrado.");
            return tam;
        } else {
            v[tam].nome = nome;
        }
        System.out.print("Digite uma breve descrição do protuto: ");
        v[tam].descricao = input.nextLine();
        System.out.print("Digite a categoria do produto: ");
        v[tam].categoria = input.nextLine();
        System.out.print("Digite o preço do produto: ");
        v[tam].preco = input.nextDouble();
        System.out.print("Digite a quantidade em estoque do produto: ");
        v[tam].qtdEstoque = input.nextInt();
        System.out.print("Digite a quantidade mínima do produto: ");
        v[tam].qtdMinima = input.nextInt();
        return tam + 1;
    }

    static void listar(Produtos[] v, int tam){
        for(int i = 0; i < tam; i++){
            System.out.println("--------" + (i + 1) + "° Produto--------");
            System.out.println("Nome: " + v[i].nome);
            System.out.println("Descrição: " + v[i].descricao);
            System.out.println("Categoria: " + v[i].categoria);
            System.out.println("preço: " + v[i].preco);
            System.out.println("Estoque: " + v[i].qtdEstoque);
            System.out.println("Quantidade mínima: " + v[i].qtdMinima);
        }
    }

    static void filtroCategoria(Produtos[] v, int tam){
        input.nextLine();
        System.out.print("Digite a categoria que você deseja filtrar: ");
        String filtro = input.nextLine();
        System.out.println("------" + filtro + "------");
        for(int i = 0; i < tam; i++){
            if (v[i].categoria.equalsIgnoreCase(filtro)) {
                System.out.println("Produto N°" + (i + 1)+ ": " + v[i].nome);
            }
        }
    }

    static void ordenarPreco(Produtos[] v, int tam){
        Produtos aux;
        for(int i = 0; i < tam - 1; i++){
            for(int j = i + 1; j < tam; j++){
                if(v[i].preco > v[j].preco){
                    aux = v[i];
                    v[i] = v[j];
                    v[j] = aux;
                }
            }
        }
        System.out.println("Produtos ordenados por preço.");
    }

    static int remover(Produtos[] v, int tam){
        input.nextLine();
        System.out.print("Digite o nome do produto que deseja remover: ");
        String remover = input.nextLine();
        int x = buscarNome(v, tam, remover);
        if (x == -1) {
            return tam;
        }

        for(int i = x; i < tam - 1; i++){
            v[i] = v[i + 1];
        }
        v[tam - 1] = null;

        return tam - 1;
    }

    static void atualizarPreco(Produtos[] v, int tam){
        input.nextLine();
        System.out.print("Digite o nome do produto que deseja alterar o preço: ");
        String nome = input.nextLine();
        int pos = buscarNome(v, tam, nome);
        if (pos != -1) {
            System.out.println("--O preço atual é: " + v[pos].preco + "R$--");
            System.out.print("Qual o novo preço: ");
            double preco = input.nextDouble();
            v[pos].preco = preco;
        } else {
            System.out.println("Produto não existe.");
        }
        

    }

    static void listarSubtotalCategoria(Produtos[] v, int tam){
    String[] categorias = new String[tam];
    int qtdCategorias = 0;

    for (int i = 0; i < tam; i++) {
        boolean existe = false;
        for (int j = 0; j < qtdCategorias; j++) {
            if (categorias[j].equalsIgnoreCase(v[i].categoria)) {
                existe = true;
                break;
            }
        }

        if (!existe) {
            categorias[qtdCategorias] = v[i].categoria;
            qtdCategorias++;
        }
    }

    double totalGeral = 0;

    for (int i = 0; i < qtdCategorias; i++) {
        String cat = categorias[i];
        double subtotal = 0;

        System.out.println("\n===== CATEGORIA: " + cat + " =====");

        for (int j = 0; j < tam; j++) {
            if (v[j] == null) continue;

            if (v[j].categoria.equalsIgnoreCase(cat)) {
                System.out.println("- " + v[j].nome + " | Preço: " + v[j].preco + " | Estoque: " + v[j].qtdEstoque);
                subtotal += v[j].preco * v[j].qtdEstoque;
            }
        }
        System.out.println("Subtotal da categoria (" + cat + "): " + subtotal + " R$");
        totalGeral += subtotal;
    }
    System.out.println("\n=======================================");
    System.out.println("TOTAL GERAL DO ESTOQUE: " + totalGeral + " R$");
    System.out.println("=======================================");
}
}
