package mx.desarrollo.delegate;

import mx.desarrollo.entity.Alumno;
import mx.desarrollo.integration.ServiceLocator;
import mx.desarrollo.entity.Usuario;

public class DelegateAlumno {
    public void saveAlumno(Alumno alumno){
        ServiceLocator.getInstanceAlumnoDAO().save(alumno);
    }

}