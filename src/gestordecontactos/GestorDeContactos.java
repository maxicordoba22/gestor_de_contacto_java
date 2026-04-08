package gestordecontactos;

import java.util.ArrayList;
import java.util.List;

public class GestorDeContactos {
    private List<Contacto> contactos;

    public GestorDeContactos() {
        this.contactos = new ArrayList<>();
    }

    public void agregarContacto(Contacto contacto) {
        contactos.add(contacto);
    }

    public Contacto buscarContacto(String nombre) {
        for (Contacto contacto : contactos) {
            if (contacto.getNombre().equalsIgnoreCase(nombre)) {
                return contacto;
            }
        }
        return null;
    }

    public void eliminarContacto(Contacto contacto) {
        contactos.remove(contacto);
    }

    public void editarContacto(Contacto contacto, String nuevoNombre, String nuevoTelefono, String nuevoEmail) {
        contacto.setNombre(nuevoNombre);
        contacto.setTelefono(nuevoTelefono);
        contacto.setEmail(nuevoEmail);
    }

    public List<Contacto> obtenerTodosLosContactos() {
        return contactos;
    }

    public static void main(String[] args) {
        GestorDeContactos gestor = new GestorDeContactos();

        // Agregar contactos
        Contacto contacto1 = new Contacto("Juan Perez", "123456789", "juan@example.com");
        Contacto contacto2 = new Contacto("Maria Gomez", "987654321", "maria@example.com");

        gestor.agregarContacto(contacto1);
        gestor.agregarContacto(contacto2);

        // Buscar y mostrar un contacto
        Contacto encontrado = gestor.buscarContacto("Juan Perez");
        if (encontrado != null) {
            System.out.println("Contacto encontrado: " + encontrado);
        } else {
            System.out.println("Contacto no encontrado.");
        }

        // Editar un contacto
        gestor.editarContacto(contacto1, "Juan Perez", "111222333", "juan.perez@example.com");

        // Eliminar un contacto
        gestor.eliminarContacto(contacto2);

        // Mostrar todos los contactos
        for (Contacto contacto : gestor.obtenerTodosLosContactos()) {
            System.out.println(contacto);
        }
    }
}
