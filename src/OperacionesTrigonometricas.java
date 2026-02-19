public class OperacionesTrigonometricas {
    double angulo;

    public OperacionesTrigonometricas(double ang) {
        this.angulo = Math.toRadians(ang);
    }

    double seno() {
        return Math.sin(angulo);
    }

    double coseno(){
        return Math.cos(angulo);
    }

    double tangente(){
        return Math.tan(angulo);
    }

    double cotangente() {
        if(Math.tan(angulo) == 0){
            return Double.NaN;
        }
        return 1 / Math.tan(angulo);
    }

    double secante() {
        if(Math.cos(angulo) == 0){
            return Double.NaN;
        }
        return 1 / Math.cos(angulo);
    }

    double cosecante() {
        if(Math.sin(angulo) == 0){
            return Double.NaN;
        }
        return 1 / Math.sin(angulo);
    }
}
