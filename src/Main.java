package com.esercizio.catalog;

import java.util.ArrayList;
import java.util.List;

import com.esercizio.catalog.entities.Prodotti;

public class Main {
  public static void main(String[] args) {

    // Lista prodotti
    List<Prodotti> libreria = new ArrayList<>();

    // Aggiungiamo prodotti
    libreria.add(new Prodotti("Il Signore degli Anelli", "Books", 120.0));
    libreria.add(new Prodotti("Ant-man", "Books", 60.0));
    libreria.add(new Prodotti("Hulk", "Books", 20.0));
    libreria.add(new Prodotti("Spiderman", "Books", 150.0));
    libreria.add(new Prodotti("HarryPotter", "none", 110.0));


    // ESERCIZIO 1
    System.out.println("Maggiore di 100€");

    List<Prodotti> libriCostosi = libreria.stream()
            .filter(l -> l.getCategory().equals("Books"))
            .filter(l -> l.getPrice() > 100)
            .toList();

    // Stampa risultati
    libriCostosi.forEach(System.out::println);
  }
}