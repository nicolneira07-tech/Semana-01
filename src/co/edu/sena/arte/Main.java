package co.edu.sena.arte;

public class Main{
  public static void main (String[] args){

    Obras obra1 = new Obras("Acacia Forrajera","Montes Paula",1100.000);
    Obras obra2 = new Obras("Muro Estación", "Hansen Stephanie",2500.000);
    Obras obra3 = new Obras("Muro Subway", "Hansen Stephanie",1900.000);
    Obras obra4 = new Obras("Muro Palafito", "Hansen Stephanie",2500.000);
    Obras obra5 = new Obras("José", "Montes Paula",1300.000);

    obra1.showInfo();
    obra2.showInfo();
    obra3.showInfo();
    obra4.showInfo();
    obra5.showInfo();

  }
}
