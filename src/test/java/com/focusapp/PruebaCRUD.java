package com.focusapp;
import java.nio.file.*;
import java.time.LocalDate;
public class PruebaCRUD {
    private static void verificar(boolean resultado){if(!resultado)throw new AssertionError("Prueba fallida");}
    public static void main(String[] args)throws Exception{Path archivo=Files.createTempFile("focus-test", ".db");try{ConexionBD base=new ConexionBD("jdbc:sqlite:"+archivo);base.inicializar();SesionDAO dao=new SesionDAO(base);LocalDate hoy=LocalDate.now();dao.insertar(new Sesion(0,"Estudio",25,hoy));var lista=dao.consultar();verificar(lista.size()==1);long id=lista.getFirst().id();verificar(dao.actualizar(new Sesion(id,"Java",50,hoy)));verificar(dao.consultar().getFirst().minutos()==50);verificar(dao.eliminar(id));verificar(dao.consultar().isEmpty());System.out.println("CRUD correcto");}finally{Files.deleteIfExists(archivo);}}
}
