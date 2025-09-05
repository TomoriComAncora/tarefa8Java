import com.carro.entity.Carros;

import java.util.Scanner;

public class Concessionaria {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    int quantidadeDeCadastros;
    double somaValoresDosCarros = 0;

    System.out.println("Digite a quantidade de carros que quer cadastrar:");
    quantidadeDeCadastros = scanner.nextInt();
    scanner.nextLine();
    Carros[] carros = new Carros[quantidadeDeCadastros];

    if (quantidadeDeCadastros > 50 || quantidadeDeCadastros < 1) {
      System.out.println("Só são aceitos números maiores que 0 e menores que 50");
      return;
    } else {
      for (int i = 0; i < carros.length; i++) {
        Carros carro = new Carros();
        System.out.println("Digite o nome do modelo do seu carro: ");
        carro.nome = scanner.nextLine();
        System.out.println("Digite o valor do seu carro: ");
        carro.valor = scanner.nextDouble();
        scanner.nextLine();
        Carros.quantidadeDeCarros += 1;

        carros[i] = carro;
      }
    }

    for (Carros cars : carros) {
      System.out.println("Nome: " + cars.nome + " - Valor: " + cars.valor);
      somaValoresDosCarros += cars.valor;
    }
    System.out.println("Carros cadastrados: " + Carros.quantidadeDeCarros);
    System.out.println("Valor total dos carros: " + somaValoresDosCarros);

    scanner.close();
  }
}
