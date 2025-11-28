package InterfazApp;

import java.util.Scanner;

import model.*;
import dao.*;
import observer.*;
import template.*;
import adapter.*;
import singleton.*;
import decorator.*;
import proxy.*;

public class InterfazApp {


    private static Scanner sc = new Scanner(System.in);


    private static RemitenteDAO rdao = new RemitenteDAODerby();
    private static SolicitudRecoleccionDAO sdao = new SolicitudRecoleccionDAODerby();
    private static EncomiendaDAO edao = new EncomiendaDAODerby();
    private static EntregaDAO entregaDAO = new EntregaDAODerby();

    private static AuditoriaObserver aud = new AuditoriaObserver();
    private static NotificacionObserver noti = new NotificacionObserver();
    private static CentroDistribucionObserver centro = new CentroDistribucionObserver();
    private static StatsObserver stats = new StatsObserver();
    private static FacturacionObserver fact = new FacturacionObserver();

    private static SolicitudRecoleccion ultimaSolicitud;
    private static Encomienda ultimaEncomienda;

    public static void main(String[] args) {

        int op;
        do {
            System.out.println("===== MENU CASOS DE USO =====");
            System.out.println("1. Registrar Remitente");
            System.out.println("2. Solicitar Recoleccion de Encomienda");
            System.out.println("3. Asignar Recolector");
            System.out.println("4. Registrar Recoleccion de Encomienda");
            System.out.println("5. Clasificar y Enviar Encomienda al Centro de Distribucion");
            System.out.println("6. Confirmar Entrega al Destinatario Final");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            op = leerEntero();

            switch (op) {
                case 1 ->
                    casoRegistrarRemitente();
                case 2 ->
                    casoSolicitarRecoleccion();
                case 3 ->
                    casoAsignarRecolector();
                case 4 ->
                    casoRegistrarRecoleccionEncomienda();
                case 5 ->
                    casoClasificarYEnviar();
                case 6 ->
                    casoConfirmarEntrega();
                case 0 ->
                    System.out.println("Saliendo...");
                default ->
                    System.out.println("Opcion invalida");
            }

            System.out.println();

        } while (op != 0);

        sc.close();
    }

     private static void casoRegistrarRemitente() {
        System.out.println("=== 1. Registrar Remitente ===");
        System.out.print("Id remitente: ");
        int id = leerEntero();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();

        Remitente remitente = new Remitente(id, nombre, email);

        remitente.agregarObserver(aud);
        remitente.agregarObserver(noti);

        RegistroRemitenteTemplate reg = new RegistroColombia(remitente, rdao);
        reg.registrar();   
    }

  
    private static void casoSolicitarRecoleccion() {
        System.out.println("=== 2. Solicitar Recoleccion de Encomienda ===");
        System.out.println("Seleccione canal de entrada:");
        System.out.println("1. Web");
        System.out.println("2. Movil");
        System.out.print("Opcion: ");
        int canal = leerEntero();

        System.out.print("Id de la solicitud: ");
        int idSol = leerEntero();

        FormularioEntrada form;
        if (canal == 2) {
            form = new MovilFormAdapter();
        } else {
            form = new WebFormAdapter();
        }


        SolicitudRecoleccion sol = form.crearSolicitud(idSol);
      
        ultimaSolicitud = sol;

    
        sol.agregarObserver(noti);
        sol.agregarObserver(stats);


        sdao.guardar(sol);


        sol.cambiarEstado("Confirmada");
    }


    private static void casoAsignarRecolector() {
        System.out.println("=== 3. Asignar Recolector ===");
        if (ultimaSolicitud == null) {
            System.out.println("Primero debe realizar la opcion 2 (Solicitar Recoleccion).");
            return;
        }

        AsignacionRecolector asign = new AsignacionRecolector();
        asign.agregarObserver(centro);
        asign.agregarObserver(noti);


        asign.asignarA(ultimaSolicitud);
    }

  
    private static void casoRegistrarRecoleccionEncomienda() {
        System.out.println("=== 4. Registrar Recoleccion de Encomienda ===");
        System.out.print("Id de encomienda: ");
        int id = leerEntero();
        System.out.print("Peso (kg): ");
        double peso = leerDouble();

        Encomienda encom = new Encomienda(id, peso);
        ultimaEncomienda = encom;

  
        encom.agregarObserver(centro);
        encom.agregarObserver(noti);

       
        edao.guardar(encom);

     
        EncomiendaInfo info = new EncomiendaBaseInfo(encom);
        info = new FotoDecorator(info);
        info = new ObservacionDecorator(info);
        System.out.println("Info Encomienda: " + info.getDescripcion());

     
        encom.cambiarEstado("Recolectada");
    }


    private static void casoClasificarYEnviar() {
        System.out.println("=== 5. Clasificar y Enviar Encomienda al Centro ===");
        if (ultimaEncomienda == null) {
            System.out.println("Primero debe registrar una encomienda (opcion 4).");
            return;
        }


        ProcesoClasificacion proc = new ClasificacionPorDestino();
        ultimaEncomienda.agregarObserver(centro); 
        proc.procesar(ultimaEncomienda);  
    }


    private static void casoConfirmarEntrega() {
        System.out.println("=== 6. Confirmar Entrega al Destinatario Final ===");
        System.out.print("Id de entrega: ");
        int id = leerEntero();

        Entrega entrega = new Entrega(id);
  
        entrega.agregarObserver(fact);
        entrega.agregarObserver(stats);

    
        PruebaEntrega prueba = new PruebaProxy();
        prueba.registrar("Foto + Geo + Firma");

    
        entrega.confirmarEntrega();

      
        entregaDAO.guardar(entrega);
    }


    private static int leerEntero() {
        while (true) {
            try {
                String linea = sc.nextLine();
                return Integer.parseInt(linea.trim());
            } catch (Exception e) {
                System.out.print("Numero invalido, intente de nuevo: ");
            }
        }
    }

    private static double leerDouble() {
        while (true) {
            try {
                String linea = sc.nextLine();
                return Double.parseDouble(linea.trim());
            } catch (Exception e) {
                System.out.print("Numero decimal invalido, intente de nuevo: ");
            }
        }
    }
}
