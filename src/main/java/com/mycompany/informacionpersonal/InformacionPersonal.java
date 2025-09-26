/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.informacionpersonal;
import java.util.HashMap;   // <-- Import necesario
/**
 *
 * @author tech
 */
public class InformacionPersonal {
    public static void main(String[] args) {
        // 1) Crear un diccionario (HashMap) con información personal
        HashMap<String, String> informacionPersonal = new HashMap<>();
        informacionPersonal.put("nombre", "Rosa Ocampos");
        informacionPersonal.put("edad", "28");
        informacionPersonal.put("ciudad", "Quito");
        informacionPersonal.put("profesion", "Ingeniera de sistemas");
        
        // 2) Acceder y modificar el valor de la clave "ciudad"
        String ciudadOriginal = informacionPersonal.get("ciudad");
        informacionPersonal.put("ciudad", "Loja");
        
        // 3) Agregar una nueva clave relacionada con la profesión
        informacionPersonal.put("especialidad_profesional", "Redes y telecomunicaciones");
        
        // 4) Verificar si "telefono" existe, si no, lo agregamos
        if (!informacionPersonal.containsKey("telefono")) {
            informacionPersonal.put("telefono", "+593 97 888 7429");
        }
        
        // 5) Eliminar la clave "edad"
        informacionPersonal.remove("edad");
        
        // 6) Imprimir resultados
        System.out.println("Ciudad original: " + ciudadOriginal);
        System.out.println("Diccionario final:");
        for (String clave : informacionPersonal.keySet()) {
            System.out.println(clave + ": " + informacionPersonal.get(clave));
        }
    }
}