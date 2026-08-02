import java.util.Scanner;

public class SistemaTeatro {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
       
        char[][] sala = new char[12][12];

        for (int i = 0; i < 12; i++){
            for (int j = 0; j < 12; j++){
                sala[i][j] = 'L';
            }
        }
         int opcao;
         double preco = 20.0;
        do {
            System.out.println("\n---- Sistema de Teatro ----");
            System.out.println("1. Ver mapa da sala");
            System.out.println("2. Reservar uma cadeira");
            System.out.println("3. Comprar cadeira");
            System.out.println("4. Cancelar reserva");
            System.out.println("5. Relatório de vendas");
            System.out.println("6. Sair");
            
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao){
                case 1: 
                    mostrarSala(sala);
                    break;
                case 2:
                    System.out.println("Linha (A-L): ");
                    char linha = sc.next().toUpperCase().charAt(0);

                    System.out.println("Coluna (1-12): ");
                    int coluna = sc.nextInt();

                    int i = linha - 'A';
                    int j = coluna - 1;

                    if(i < 0 || i >= 12 || j < 0 || j >= 12){
                        System.out.println("Posição Invalida");
                    } else if (sala[i][j] == 'L'){
                        sala[i][j] = 'R';
                        System.out.println("Cadeira Reservada!");
                    } else {
                        System.out.println("Cadeira já ocupada ou reservada");
                    }
                    break;
                case 3:
                    System.out.println("Linha (A-L):");
                    char linhaC = sc.next().toUpperCase().charAt(0);

                    System.out.println("Coluna (1-12): ");
                    int colunaC = sc.nextInt();

                    int iC = linhaC - 'A';
                    int jC = colunaC - 1;

                    if(iC < 0 || iC >= 12 || jC < 0 || jC >= 12){
                        System.out.println("Posição Invalida");
                    } else if (sala[iC][jC] == 'X') {
                        System.out.println("Cadeira já ocupada");       
                    } else if (sala[iC][jC] == 'L'){
                        sala[iC][jC] = 'X';
                        System.out.println("Cadeira comprada! Agradeçemos pela preferência!");                          
                    } else if (sala[iC][jC] == 'R'){
                        sala[iC][jC] = 'X';
                        System.out.println("Reserva realizada! Pago os 50% restantes");
                    }
                    
                    break;
                case 4:
                    System.out.println("Linha (A-L): ");
                    char linhaCan = sc.next().toUpperCase().charAt(0);

                    System.out.println("Coluna (1-12): ");
                    int colunaCan = sc.nextInt();

                    int iCan = linhaCan - 'A';
                    int jCan = colunaCan - 1;

                    if (iCan < 0 || iCan >= 12 || jCan <0 || jCan >= 12){
                        System.out.println("Posição Invalida");
                    } else if (sala[iCan][jCan] == 'R') {
                        sala[iCan][jCan] = 'L';
                        System.out.println("Reserva cancelada! Reembolso dos 50% realizado.");    
                    } else if (sala[iCan][jCan] == 'L'){
                        System.out.println("Cadeira já está livre");
                    } else{
                        System.out.println("Cadeira comprada, não é possível cancelar");
                    }
                    break;
                case 5:
                    int livres = 0;
                    int reservadas = 0;
                    int ocupadas = 0;
                    
                    for (int x = 0; x < 12; x++){
                        for (int y = 0; y < 12; y++){
                            if (sala[x][y] == 'L'){
                                livres++;
                            } else if (sala[x][y] == 'R'){
                                reservadas++;
                            } else if (sala[x][y] == 'X'){
                                ocupadas++;
                            }
                        }
                    }

                    double totalArrecadado = ocupadas * preco;
                    double totalReservas = reservadas * (preco/2);
                    double receitaPotencial = totalArrecadado + totalReservas;  

                    System.out.println("\n ---- RELATÓRIO ----");
                    System.out.println("Livres: "+ livres);
                    System.out.println("Reservas: "+ reservadas);
                    System.out.println("Ocupadas: "+ ocupadas);

                    System.out.println("Total Arrecadado: R$ "+ totalArrecadado);
                    System.out.println("Total em Reservas: R$ "+ totalReservas);
                    System.out.println("Receita Potencial: R$ "+ receitaPotencial);
                    break;
                case 6:
                    System.out.println("Saindo...");
                    break;
              
                default:
                    System.out.println("Opção inválida. Tente novamente."); 

            }
          
        } while (opcao != 6);

        sc.close();

    }
    public static void mostrarSala(char[][] sala){
        System.out.println("\nMapa da Sala:");

        for (int i = 0; i < sala.length; i++){
            for (int j = 0; j < sala[i].length; j++){

                if (sala[i][j] == 'L'){
                    System.out.print("\u001B[32m[L]\u001B[0m ");
                } else if (sala[i][j] == 'R'){
                    System.out.print("\u001B[33m[R]\u001B[0m ");
                } else if (sala[i][j] == 'X'){
                    System.out.print("\u001B[31m[X]\u001B[0m ");
                }   
            
            }
            System.out.println();
        }
    }
}