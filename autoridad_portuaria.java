import java.util.Scanner;
public class autoridad_portuaria {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] nombres = new String[10];
        String[] tipos = new String[10];
        String[] registros = new String[10];
        String[] origenes = new String[10];
        String[] capitanes = new String[10];
        String[] fechasIngreso = new String[10];
        String[] estados = new String[10];
        int total = 0;
        int opcion;
        //-------------------------------------------//
        //--|menu_principal_de_autoridad_portuaria|--//
        //-------------------------------------------//
        do {
            System.out.println("menu principal de autoridad portuaria");
            System.out.println("1) Registrar embarcacion");
            System.out.println("2) Editar embarcacion");
            System.out.println("3) Listar embarcaciones");
            System.out.println("4) Buscar embarcacion");
            System.out.println("5) Eliminar embarcacion");
            System.out.println("6) Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = entrada.nextInt();
            entrada.nextLine();
            switch (opcion) {
                //---------------------------//
                //--|registrar_embarcacion|--//
                //---------------------------//
                case 1:
                    int id = total + 1;
                    System.out.println("registro de la embarcacion");
                    System.out.println("id de la embarcacion a registrar: " + id);
                    System.out.print("nombre de la embarcacion: ");
                    nombres[total] = entrada.nextLine();
                    System.out.print("tipo de embarcacion: ");
                    tipos[total] = entrada.nextLine();
                    System.out.print("numero de registro: ");
                    registros[total] = entrada.nextLine();
                    System.out.print("pais de origen: ");
                    origenes[total] = entrada.nextLine();
                    System.out.print("nombre del responsable o capitan: ");
                    capitanes[total] = entrada.nextLine();
                    System.out.print("fecha de ingreso: ");
                    fechasIngreso[total] = entrada.nextLine();
                    System.out.print("estado de la operacion: ");
                    estados[total] = entrada.nextLine();
                    System.out.println("Embarcacion registrada correctamente.");
                    total++;
                    break;
                //------------------------//
                //--|editar_embarcacion|--//
                //------------------------//
                case 2:
                    if (total == 0) {
                        System.out.println("No existen embarcaciones registradas.");
                        break;
                    }
                    System.out.println("Datos de las embarcaciones");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Nombre: " + nombres[i] + " | Tipo: " + tipos[i] + " | Registro: " + registros[i] + " | Origen: " + origenes[i] + " | Capitan: " + capitanes[i] + " | Ingreso: " + fechasIngreso[i] + " | Estado: " + estados[i]);
                    }
                    System.out.print("Ingrese el ID de la embarcacion: ");
                    int idBuscar = entrada.nextInt();
                    entrada.nextLine();
                    if (idBuscar >= 1 && idBuscar <= total) {
                        int posicion = idBuscar - 1;
                        System.out.println("Editar el dato de la embarcacion");
                        System.out.print("Nuevo nombre de la embarcacion: ");
                        nombres[posicion] = entrada.nextLine();
                        System.out.print("Nuevo tipo de embarcacion: ");
                        tipos[posicion] = entrada.nextLine();
                        System.out.print("Nuevo numero de registro: ");
                        registros[posicion] = entrada.nextLine();
                        System.out.print("Nuevo pais de origen: ");
                        origenes[posicion] = entrada.nextLine();
                        System.out.print("Nuevo nombre del responsable o capitan: ");
                        capitanes[posicion] = entrada.nextLine();
                        System.out.print("Nueva fecha de ingreso: ");
                        fechasIngreso[posicion] = entrada.nextLine();
                        System.out.print("Nuevo estado de la operacion: ");
                        estados[posicion] = entrada.nextLine();
                        System.out.println("Embarcacion actualizada correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //--------------------------//
                //--|listar_embarcaciones|--//
                //--------------------------//
                case 3:
                    if (total == 0) {
                        System.out.println("No existen embarcaciones registradas.");
                    } else {
                        System.out.println("Lista de embarcaciones");
                        for (int i = 0; i < total; i++) {
                            System.out.println("ID: " + (i + 1) + " | Nombre: " + nombres[i] + " | Tipo: " + tipos[i] + " | Registro: " + registros[i] + " | Origen: " + origenes[i] + " | Capitan: " + capitanes[i] + " | Ingreso: " + fechasIngreso[i] + " | Estado: " + estados[i]);
                        }
                    }
                    break;
                //------------------------//
                //--|buscar_embarcacion|--//
                //------------------------//
                case 4:
                    if (total == 0) {
                        System.out.println("No existen embarcaciones registradas.");
                        break;
                    }
                    System.out.println("busqueda de embarcacion");
                    System.out.print("ingresa la id para buscar embarcacion: ");
                    int idBusqueda = entrada.nextInt();
                    entrada.nextLine();
                    if (idBusqueda >= 1 && idBusqueda <= total) {
                        int posicion = idBusqueda - 1;
                        System.out.println("Datos de la embarcacion encontrada:");
                        System.out.println("ID: " + idBusqueda + " | Nombre: " + nombres[posicion] + " | Tipo: " + tipos[posicion] + " | Registro: " + registros[posicion] + " | Origen: " + origenes[posicion] + " | Capitan: " + capitanes[posicion] + " | Ingreso: " + fechasIngreso[posicion] + " | Estado: " + estados[posicion]);
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //--------------------------//
                //--|eliminar_embarcacion|--//
                //--------------------------//
                case 5:
                    if (total == 0) {
                        System.out.println("No existen embarcaciones registradas.");
                        break;
                    }
                    System.out.println("Datos de las embarcaciones");
                    for (int i = 0; i < total; i++) {
                        System.out.println("ID: " + (i + 1) + " | Nombre: " + nombres[i] + " | Tipo: " + tipos[i] + " | Registro: " + registros[i] + " | Origen: " + origenes[i] + " | Capitan: " + capitanes[i] + " | Ingreso: " + fechasIngreso[i] + " | Estado: " + estados[i]);
                    }
                    System.out.print("Ingrese el ID de la embarcacion a eliminar: ");
                    int idEliminar = entrada.nextInt();
                    entrada.nextLine();
                    if (idEliminar >= 1 && idEliminar <= total) {
                        int posicion = idEliminar - 1;
                        for (int i = posicion; i < total - 1; i++) {
                            nombres[i] = nombres[i + 1];
                            tipos[i] = tipos[i + 1];
                            registros[i] = registros[i + 1];
                            origenes[i] = origenes[i + 1];
                            capitanes[i] = capitanes[i + 1];
                            fechasIngreso[i] = fechasIngreso[i + 1];
                            estados[i] = estados[i + 1];
                        }
                        total--;
                        System.out.println("Embarcacion eliminada correctamente.");
                    } else {
                        System.out.println("ID no encontrada.");
                    }
                    break;
                //------------------------------//
                //--|salir_del_menu_principal|--//
                //------------------------------//
                case 6:
                    System.out.println("Gracias por utilizar Autoridad Portuaria.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 6);
        entrada.close();
    }
}