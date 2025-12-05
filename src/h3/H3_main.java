package h3;

public class H3_main {

    public static void main(String[] args) {

      
        Mensch M = new Mensch();

        M.setName("Jona");
        M.setGebJahr(2004);
        M.setAlter();

        System.out.println("Name: " + M.getName());
        System.out.println("Geburtsjahr: " + M.getGebJahr());
        System.out.println("Alter: " + M.getAlter());
    }
}