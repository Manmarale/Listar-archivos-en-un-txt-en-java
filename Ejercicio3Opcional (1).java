/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject2;
import java.io.*;
import java.io.IOException;
/**
 *
 * @author alejandro.escudero
 */
public class Ejercicio3Opcional {

    public static void main(String[] args)throws IOException{
        String rutaInicial = ".";
        String archivoSalida = "listado_directorios.txt";
        try(FileWriter fw = new FileWriter(archivoSalida);
                BufferedWriter bw = new BufferedWriter(fw)){
            File directorio = new File(rutaInicial);
            bw.write("Listado recursivo de directorios");
            bw.newLine();
            bw.write("Directorio base: " + directorio.getAbsolutePath());
            bw.newLine();
            
            listarDirectorioConBuffer(directorio,0,bw);
            
            bw.newLine();
            bw.write("fin del listado");
            bw.newLine();
            
            System.out.println("listado guardado en: " + archivoSalida);
                    
        }catch(IOException e){
            System.out.println("Error: " + e.getMessage());
        }
    }
    public static void listarDirectorioConBuffer(File directorio, int nivel, BufferedWriter bw) throws IOException{
        
        File[] archivos = directorio.listFiles();
        
        String sangria = "  ".repeat(nivel);
        for(File archivo : archivos){
            String tipo = archivo.isDirectory() ? "[CARPETA]" : "[ARCHIVO]";
            bw.write(sangria + tipo + " " + archivo.getName());
            if(archivo.isFile()){
                bw.write(" (" + archivo.length() + "bytes)");
                
            }
            bw.newLine();
            System.out.println(sangria + tipo + " " + archivo.getName());
            
            if (archivo.isDirectory()) {
                listarDirectorioConBuffer(archivo, nivel + 1, bw);
            }
            
        }
        
    
}}
