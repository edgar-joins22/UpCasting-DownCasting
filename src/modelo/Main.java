/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author edg05
 */
public class Main {
    public static void main(String[] args) {
        
        //INSTANCIAR UN OBJETO O CREAR UN OBJETO
        Persona p1=new Persona(1001, "Juan Pérez", "1002003001", "Ibarra", 992937789, "jp@gmail.com", false, "23/01/1990");
        
       // Socio s1=new Socio(101, 123456, "01/01/2000", "A");
       
       
       //UPCASTING-> Trandaforma del objeto padre al hijo 
       Persona pu1 = new Socio();
        pu1.setIdPersona(1001);
        pu1.setDireccion("Urcuqui");
        pu1.setCedula("1004267579");
      
       //DOWNCASTING-> Trandaforma del objeto hijo al padre 
       //casting -- (cambiar el tipo de dato a otro)
       Socio pi1 = (Socio)pu1;
       pi1.setIdSocio(102);
       pi1.setEmail("edgar02@gmail.com");
       
        System.out.println("Socio" +pi1.toString());
        
       
    }
}
