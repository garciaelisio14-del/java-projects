/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jdbc002;

/**
 *
 * @author elisiogarcia
 */
public class Autor {

    private static int autorID;
    private static String firstName;
    private static String lastName;

    public Autor(int aInt, String string, String string1) {
    }
    
    

    public static int getAutorID() {
        return autorID;
    }

    public static void setAutorID(int autorID) {
        Autor.autorID = autorID;
    }

    public static String getFirstName() {
        return firstName;
    }

    public static void setFirstName(String firstName) {
        Autor.firstName = firstName;
    }

    public static String getLastName() {
        return lastName;
    }

    public static void setLastName(String lastName) {
        Autor.lastName = lastName;
    }

}
