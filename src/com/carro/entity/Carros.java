package com.carro.entity;

public class Carros {
  public String nome;
  public static int quantidadeDeCarros = 0;
  public double valor = 0;

  @Override
  public String toString() {
    return "nome: "
        + nome
        + "\nvalor: "
        + valor
        + "\nquantidade de carros cadastrados: "
        + quantidadeDeCarros
        + ".";
  }
}
