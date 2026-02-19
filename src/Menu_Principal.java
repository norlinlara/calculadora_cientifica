private void manejardorMenuArimetricas() {
    int opcion;
    double n1 = 0, n2 = 0;
    do {
        ms.menuAritmetricas();
        System.out.println("Selecciona una opcion: ");
        opcion = sc.nextInt();
        if (opcion != -1) {
            System.out.println("Ingrese el primer numero: ");
            n1 = sc.nextInt();
            System.out.println("Ingrese el segundo numero: ");
            n2 = sc.nextInt();
        }
    }while(opcion!=-1);
}





    }
