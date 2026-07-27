
package profesores1;

import java.util.Vector;

public class Prueba {

    Vector profesores1;

    public static void main(String[] args) {

        Prueba prueba = new Prueba();

        prueba.profesores1 = new Vector();

        Profesor profesor1 = new Profesor();
        ProfesorTitular profesor2 = new ProfesorTitular();

        prueba.profesores1.add(profesor1);
        prueba.profesores1.add(profesor2);

        for (int i = 0; i < prueba.profesores1.size(); i++) {

            Profesor p = (Profesor) prueba.profesores1.elementAt(i);

            p.imprimir();

        }

    }

}
