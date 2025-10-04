package exercice1;

public class TestTriplet {
    public static void main(String[] args) {
        // Triplet d'entiers
        Triplet<Integer> tInt = new Triplet<>(1, 2, 3);
        tInt.affiche();  

        Triplet<String> tStr = new Triplet<>("A", "B", "C");
        tStr.affiche();  

        System.out.println("Second élément de tInt : " + tInt.getSecond());

        Triplet<Integer> tSwap = tInt.swapPremierSecond();
        tSwap.affiche(); 
        Triplet<Integer> tCopy = new Triplet<>(1, 2, 3);
        System.out.println("tInt.equals(tCopy) ? " + tInt.equals(tCopy));
    }
}
