public class Array_13 {
    public static void main(String[] args) {
        int [] edades={25,30,18,25,14};
        int sumaEdades=0;
        int promedioEdades=0;

        for (int i = 0; i < edades.length; i++) {
            sumaEdades+=edades[i];
        }
        promedioEdades=sumaEdades/5;
        System.out.println("El promedio de las edades es: " + promedioEdades);
    }
}
