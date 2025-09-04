import accidentes.*;

import java.util.Date;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Carro c1 = new Carro("ABC123", "A", 2025);
        Carro c2 = new Carro("DEF123", "B", 2006);
        Carro c3 = new Carro("HIJ123", "A", 2014);
        Carro c4 = new Carro("KLM123", "A", 2018);
        Carro c5 = new Carro("NOP123", "B", 2022);
        Carro c6 = new Carro("QRS123", "C", 2009);

        Comentario com1 = new Comentario("Muy buen carro, corre mucho", "2025-09-25");
        Comentario com2 = new Comentario("Muy mal carro, no corre nada", "2023-03-26");
        Comentario com4 = new Comentario("Muy buen carro, no se queda sin gasolina", "2024-08-13");
        Comentario com3 = new Comentario("Muy mal carro, no frena nada", "2025-04-09");
        Comentario com5 = new Comentario("Muy buen carro, muy comodo", "2024-12-04");
        Comentario com6 = new Comentario("Muy buen carro, el volante pulla con un palito", "2023-06-17");

        Date d1 = new Date(2023, 8, 3);
        Date d2 = new Date(2024, 4, 23);
        Date d3 = new Date(2025, 9, 18);
        Incidente i1 = new Incidente(123L, "Falla de la transmision", d1, "124");
        Incidente i2 = new Incidente(456L, "Choque", d2, "126");
        Incidente i3 = new Incidente(789L, "Defecto de fabrica", d3, "128");

        Marca m1 = new Marca(11L, "Subaru", "Japon");
        Marca m2 = new Marca(22L, "Mercedes", "Alemania");
        Marca m3 = new Marca(33L, "BMW", "Alemmania");

        Dueno D1 = new Dueno(1L, "Oswald", "Disney", "123");
        Dueno D2 = new Dueno(2L, "Hortencia", "Goofy", "124");
        Dueno D3 = new Dueno(3L, "Pete", "Big", "125");
        Dueno D4 = new Dueno(4L, "Goofy", "Goofy", "126");
        Dueno D5 = new Dueno(5L, "Horace", "Gremlin", "127");
        Dueno D6 = new Dueno(6L, "Prescott", "Gremlin", "128");

        ArrayList<Carro> carros = new ArrayList<>();
        ArrayList<Marca> Marcas = new ArrayList<>();
        ArrayList<Dueno> Duenos = new ArrayList<>();
        ArrayList<Incidente> Incidentes = new ArrayList<>();

        int opcion;
        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Insertar nueva dueno");
            System.out.println("2. Insertar nueva marca");
            System.out.println("3. Insertar nuevo carro");
            System.out.println("4. Insertar nuevo incidente");
            System.out.println("5. Insertar comentario a un carro");
            System.out.println("6. Marca mas vendida");
            System.out.println("7. Marca con mas incidentes");
            System.out.println("8. Pais de origen mas comun y cuantos carros tiene");
            System.out.println("9. Incidentes cada dueno");
            System.out.println("10. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("ID: ");
                    long id = sc.nextLong();
                    sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Apellido: ");
                    String apellido = sc.nextLine();
                    System.out.print("Telefono: ");
                    String telefono = sc.nextLine();
                    Dueno nuevod = new Dueno(id, nombre, apellido, telefono);
                    Duenos.add(nuevod);
                    System.out.println("Dueño agregado");
                    break;
                case 2:
                    System.out.print("ID: ");
                    long idm = sc.nextLong();
                    sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombrem = sc.nextLine();
                    System.out.print("Pais: ");
                    String pais = sc.nextLine();
                    Marca nueva = new Marca(idm, nombrem, pais);
                    Marcas.add(nueva);
                    System.out.println("Marca agregada.");
                    break;
                case 3:
                    System.out.print("Placa: ");
                    String placa = sc.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = sc.nextLine();
                    System.out.print("Año: ");
                    int anio = sc.nextInt();
                    sc.nextLine();
                    System.out.print("ID de la marca: ");
                    long idMarca = sc.nextLong();
                    sc.nextLine();
                    System.out.print("Telefono: ");
                    String telefonoc = sc.nextLine();
                    Marca marca = null;
                    for (Marca m : Marcas) {
                        if (m.getId() == idMarca) {
                            marca = m;
                            break;
                        }
                    }
                    Dueno dueno = null;
                    for (Dueno d : Duenos) {
                        if (d.getTelefono().equals(telefonoc)) {
                            dueno = d;
                            break;
                        }
                    }
                    if (marca != null && dueno != null) {
                        Carro nuevoc = new Carro(placa, modelo, anio);
                        nuevoc.setMarca(marca);
                        dueno.vincularCarro(nuevoc);
                        System.out.println("Carro agregado.");
                        carros.add(nuevoc);
                    } else {
                        System.out.println("Marca/dueño no encontrado/s.");
                    }
                    break;
                case 4:
                    System.out.print("ID del incidente: ");
                    long idi = sc.nextLong(); sc.nextLine();
                    System.out.print("Tipo de incidente: ");
                    String tipo = sc.nextLine();
                    System.out.print("Fecha (yyyy-MM-dd): ");
                    String fechai = sc.nextLine();
                    System.out.print("Teléfono del dueño: ");
                    String telefonoi = sc.nextLine();

                    String [] partes =fechai.split("-");
                    Date fecha = new Date(Integer.parseInt(partes[0]) - 1900, Integer.parseInt(partes[1]) - 1, Integer.parseInt(partes[2]));
                    Dueno duenoi = null;
                    for (Dueno d : Duenos) {
                        if (d.getTelefono().equals(telefonoi)) {
                            duenoi = d;
                            break;
                        }
                    }
                    if (duenoi != null) {
                        Incidente nuevo = new Incidente(idi, tipo, fecha, telefonoi);
                        duenoi.agregarIncidente(nuevo);
                        System.out.println("Incidente agregado");
                    }else {
                        System.out.println("Incidente no encontrado");
                    }
                    break;
                case 5:
                    System.out.print("Placa del carro: ");
                    String placac = sc.nextLine();

                    Carro carro = null;
                    for (Carro c : carros) {
                        if (c.getPlaca().equals(placac)) {
                            carro = c;
                            break;
                        }
                    }

                    if (carro != null) {
                        System.out.println("Descripcion:");
                        String descripcion = sc.nextLine();
                        System.out.print("Fecha (yyyy-MM-dd): ");
                        String fechac = sc.nextLine();
                        Comentario nuevoc = new Comentario(descripcion, fechac);
                        carro.agregarComentario(nuevoc);
                        System.out.println("Comentario agregado.");
                    }else {
                        System.out.println("Carro no encontrado");
                    }
                    break;
                case 6:
                    Marca masV = null;
                    int maxCarros = 0;

                    for (Marca marcaMV : Marcas) {
                        int cantidad = marcaMV.getCarros().size();
                        if (cantidad > maxCarros) {
                            maxCarros = cantidad;
                            masV = marcaMV;
                        }
                    }
                    if (masV != null) {
                        System.out.println("Marca más vendida: " + masV.getNombre() +
                                " (" + maxCarros + " carros)");
                    } else {
                        System.out.println("No hay marcas registradas.");
                    }
                    break;
                case 7:
                    Marca marcaIn = null;
                    int maxIn = 0;

                    for (Marca marcaIN : Marcas) {
                        int totalIn = 0;

                        for (Carro nuevoc : marcaIN.getCarros()) {
                            for (Dueno duenod : nuevoc.getDuenos()) {
                                totalIn += duenod.getIncidentes().size();
                            }
                        }

                        if (totalIn > maxIn) {
                            maxIn = totalIn;
                            marcaIn = marcaIN;
                        }
                    }

                    if (marcaIn != null) {
                        System.out.println("Marca con más incidentes: " + marcaIn.getNombre() +
                                " (" + maxIn + " incidentes)");
                    } else {
                        System.out.println("No hay incidentes registrados.");
                    }
                    break;
                case 8:
                    ArrayList<String> paises = new ArrayList<>();
                    ArrayList<Integer> Cantidadp = new ArrayList<>();
                    for (Marca marcap : Marcas) {
                        String paisp = marcap.getPais();
                        int cantidadCarros = marcap.getCarros().size();

                        if (paises.contains(paisp)) {
                            int index = paises.indexOf(paisp);
                            Cantidadp.set(index, Cantidadp.get(index) + cantidadCarros);
                        } else {
                            paises.add(paisp);
                            Cantidadp.add(cantidadCarros);
                        }
                    }

                    String paisMC = null;
                    int maxp = 0;

                    for (int i = 0; i < paises.size(); i++) {
                        if (Cantidadp.get(i) > maxp) {
                            maxp = Cantidadp.get(i);
                            paisMC = paises.get(i);
                        }
                    }

                    if (paisMC != null) {
                        System.out.println("País de origen más común: " + paisMC +
                                " (" + maxp + " carros)");
                    } else {
                        System.out.println("No hay países registrados.");
                    }
                    break;
                case 9:
                    for (Dueno Dueno : Duenos) {
                        String mostrarIN = Dueno.mostrarIncidentes();
                        System.out.println(mostrarIN);
                    }
                case 10:
                    System.out.print("Saliendo");
                    break;
            }
        }while (opcion != 10);
    }
}
