public class OperacionesLogaritmicas {
    double n1;

    public OperacionesLogaritmicas(double num1){
        this.n1=num1;
    }

    double logBase10() {
        return Math.log10(n1);
    }

    double logNatural() {
        return Math.log(n1);
    }

    double logBase(double base) {
        return Math.log(n1) / Math.log(base);
    }
}
