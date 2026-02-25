Public class Main{
    public static void main (String[] args){
        Animal a = new Animal("Animal generico", 5);
        System.out.println("--- Animal ---");
        a.hacerSonido();

        System.out.println();

        Perro p = new Perro("Rex", 3, "Labrador");
        System.out.println("--- Perro ---");
        p.hacerSonido();
    }
}