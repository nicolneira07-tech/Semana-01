package co.edu.sena.arte;

public class Obras {
  // Atributos
  String title;
  String artist;
  double price;

  // Constructor
  public Obras(String title, String artist, double price) {
    this.title = title;
    this.artist = artist;
    this.price = price;
  }

  // funcion para mostrar info
  public void showInfo() {
    System.out.println("Título: " + title);
    System.out.println("Autor: " + artist);
    System.out.println("Precio: $" + price);
    System.out.println("------------------");
  }
}
