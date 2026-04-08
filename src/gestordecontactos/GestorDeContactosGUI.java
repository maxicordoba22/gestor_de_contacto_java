package gestordecontactos;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GestorDeContactosGUI extends JFrame {
    private GestorDeContactos gestor;
    private DefaultListModel<String> listModel;
    private JList<String> list;
    private JTextField nombreField;
    private JTextField telefonoField;
    private JTextField emailField;

    public GestorDeContactosGUI() {
        gestor = new GestorDeContactos();
        listModel = new DefaultListModel<>();
        list = new JList<>(listModel);

        setTitle("Gestor de Contactos");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5);
        c.fill = GridBagConstraints.HORIZONTAL;

        c.gridx = 0;
        c.gridy = 0;
        panel.add(new JLabel("Nombre:"), c);
        c.gridx = 1;
        nombreField = new JTextField(20);
        panel.add(nombreField, c);

        c.gridx = 0;
        c.gridy = 1;
        panel.add(new JLabel("Teléfono:"), c);
        c.gridx = 1;
        telefonoField = new JTextField(20);
        panel.add(telefonoField, c);

        c.gridx = 0;
        c.gridy = 2;
        panel.add(new JLabel("Email:"), c);
        c.gridx = 1;
        emailField = new JTextField(20);
        panel.add(emailField, c);

        JButton addButton = new JButton("Añadir Contacto");
        addButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                String nombre = nombreField.getText();
                String telefono = telefonoField.getText();
                String email = emailField.getText();
                if (!nombre.isEmpty() && !telefono.isEmpty() && !email.isEmpty()) {
                    Contacto contacto = new Contacto(nombre, telefono, email);
                    gestor.agregarContacto(contacto);
                    listModel.addElement(contacto.toString());
                    nombreField.setText("");
                    telefonoField.setText("");
                    emailField.setText("");
                } else {
                    JOptionPane.showMessageDialog(null, "Todos los campos son obligatorios.");
                }
            }
        });
        c.gridx = 0;
        c.gridy = 3;
        panel.add(addButton, c);

        JButton editButton = new JButton("Editar Contacto");
        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = list.getSelectedIndex();
                if (selectedIndex != -1) {
                    String selectedContact = list.getSelectedValue();
                    for (Contacto contacto : gestor.obtenerTodosLosContactos()) {
                        if (contacto.toString().equals(selectedContact)) {
                            String nuevoNombre = JOptionPane.showInputDialog("Nuevo nombre:", contacto.getNombre());
                            String nuevoTelefono = JOptionPane.showInputDialog("Nuevo teléfono:", contacto.getTelefono());
                            String nuevoEmail = JOptionPane.showInputDialog("Nuevo email:", contacto.getEmail());
                            gestor.editarContacto(contacto, nuevoNombre, nuevoTelefono, nuevoEmail);
                            listModel.setElementAt(contacto.toString(), selectedIndex);
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Selecciona un contacto para editar.");
                }
            }
        });
        c.gridx = 0;
        c.gridy = 4;
        panel.add(editButton, c);

        JButton deleteButton = new JButton("Eliminar Contacto");
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = list.getSelectedIndex();
                if (selectedIndex != -1) {
                    String selectedContact = list.getSelectedValue();
                    for (Contacto contacto : gestor.obtenerTodosLosContactos()) {
                        if (contacto.toString().equals(selectedContact)) {
                            gestor.eliminarContacto(contacto);
                            listModel.remove(selectedIndex);
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Selecciona un contacto para eliminar.");
                }
            }
        });
        c.gridx = 0;
        c.gridy = 5;
        panel.add(deleteButton, c);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(list), BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        new GestorDeContactosGUI();
    }
}
