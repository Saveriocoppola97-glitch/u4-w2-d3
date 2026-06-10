import entities.Customer;
import entities.Prodotti;

import java.util.ArrayList;
import java.util.List;

public class Main {
  public static void main(String[] args) {

    List<Prodotti> libreria = new ArrayList<>();

    libreria.add(new Prodotti(1L, "Il Signore degli Anelli", "Books", 120.0));
    libreria.add(new Prodotti(2L, "Ant-man", "Action", 60.0));
    libreria.add(new Prodotti(3L, "Hulk", "Action", 120.0));
    libreria.add(new Prodotti(4L, "Spiderman", "Action", 150.0));
    libreria.add(new Prodotti(5L, "HarryPotter", "Books", 110.0));

    List<Customer> clienti = new ArrayList<>();

    clienti.add(new Customer(1L, "Saverio Casabianca", 1));
    clienti.add(new Customer(2L, "Brandon Casabianca", 2));

    System.out.println("Libri costosi:");

    libreria.stream()
            .filter(p -> p.getCategory().equals("Books"))
            .filter(p -> p.getPrice() > 100)
            .forEach(System.out::println);
  }
}