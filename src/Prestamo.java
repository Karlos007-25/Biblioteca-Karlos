public class Prestamo {

    public static final int DIAS_MAXIMOS_PRESTAMO = 15;
    public static final double MULTA_POR_DIA = 0.25;

    private Libro l;
    private Socio s;
    private int d;

    public Prestamo(Libro l, Socio s, int d) {
        this.l = l;
        this.s = s;
        this.d = d;
    }

    public Libro getL() {
        return l;
    }

    public Socio getS() {
        return s;
    }

    public int getD() {
        return d;
    }

    // calcula la multa
    public double calc(int hoy) {
        int x = hoy - d;
        double m = 0;
        if (x > DIAS_MAXIMOS_PRESTAMO) {
            m = (x - 15) * MULTA_POR_DIA;
            if (m > 5) {
                m = 5;
            }
        }
        return m;
    }
}
