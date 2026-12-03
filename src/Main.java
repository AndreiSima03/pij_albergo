public class Main {
    public static void main(String[] args) {
        int nc = 101;
        double cg = 40.0;
        int giorni = 5;
        char tipoCamera = 'S';


        CameraAlbergo camera = new CameraAlbergo(nc, cg);
        double costoTotale = camera.calcCosto(giorni, tipoCamera);


        System.out.println("N. Camera: " + camera.getNumeroCamera());
        System.out.println("Tipo camera: " + tipoCamera);
        System.out.println("Costo giornaliero: " + camera.getCostoGiornaliero() + " EUR");
        System.out.println("Giorni di permanenza: " + giorni);
        System.out.println("Costo totale da pagare: " + costoTotale + " EUR");
    }
}
