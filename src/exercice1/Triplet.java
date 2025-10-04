package exercice1;


public class Triplet<T> {
    private final T premier;
    private final T second;
    private final T troisieme;

    public Triplet(T premier, T second, T troisieme) {
        this.premier   = premier;
        this.second    = second;
        this.troisieme = troisieme;
    }

    public T getPremier() {
        return premier;
    }

    public T getSecond() {
        return second;
    }

    public T getTroisieme() {
        return troisieme;
    }

    public void affiche() {
        System.out.println("Triplet : [" + premier + ", " + second + ", " + troisieme + "]");
    }

    public Triplet<T> swapPremierSecond() {
        return new Triplet<>(second, premier, troisieme);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Triplet)) return false;
        Triplet<?> t = (Triplet<?>) o;
        return premier.equals(t.premier) &&
               second.equals(t.second) &&
               troisieme.equals(t.troisieme);
    }

    @Override
    public int hashCode() {
        int result = premier.hashCode();
        result = 31 * result + second.hashCode();
        result = 31 * result + troisieme.hashCode();
        return result;
    }
}

