package Jc.presentacion;

import Jc.dominio.Usuarios;
import Jc.infraestructura.UsuarioRepositorio;
import javax.swing.*;
import java.awt.*;

public class FrmUsuarios extends JFrame {
    private JTextField txtUsuario;
    private JTextField txtCedula;
    private JTextField txtEdad;
    private JTextField txtRuta;
    private JTextField txtRegistroPago;

    private JButton btnGuardar;
    private JButton btnBorrar;

    private UsuarioRepositorio repositorio;
    private Runnable alGuardar;

    public FrmUsuarios(UsuarioRepositorio repositorio) {
        this(repositorio, null);
    }

    public FrmUsuarios(UsuarioRepositorio repositorio, Runnable alGuardar) {
        this.repositorio = repositorio;
        this.alGuardar = alGuardar;
        configurarVentana();
        inicializarComponentes();
        configurarEventos();
    }

    private void configurarVentana() {
        setTitle("Registro de Usuarios - Sistema de Transporte");
        setSize(420, 320);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
    }

    private void inicializarComponentes() {
        JPanel panelCampos = new JPanel(new GridLayout(5, 2, 10, 10));
        panelCampos.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

        panelCampos.add(new JLabel("Usuario (Nombre):"));
        txtUsuario = new JTextField();
        panelCampos.add(txtUsuario);

        panelCampos.add(new JLabel("Cédula:"));
        txtCedula = new JTextField();
        panelCampos.add(txtCedula);

        panelCampos.add(new JLabel("Edad:"));
        txtEdad = new JTextField();
        panelCampos.add(txtEdad);

        panelCampos.add(new JLabel("Ruta:"));
        txtRuta = new JTextField();
        panelCampos.add(txtRuta);

        panelCampos.add(new JLabel("Registro de Pago:"));
        txtRegistroPago = new JTextField();
        panelCampos.add(txtRegistroPago);

        add(panelCampos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnGuardar = new JButton("Guardar");
        btnBorrar = new JButton("Borrar");

        panelBotones.add(btnGuardar);
        panelBotones.add(btnBorrar);

        add(panelBotones, BorderLayout.SOUTH);
    }

    private void configurarEventos() {
        btnBorrar.addActionListener(e -> limpiarCampos());
        btnGuardar.addActionListener(e -> guardarUsuario());
    }

    private void limpiarCampos() {
        txtUsuario.setText("");
        txtCedula.setText("");
        txtEdad.setText("");
        txtRuta.setText("");
        txtRegistroPago.setText("");
        txtUsuario.requestFocus();
    }

    private void guardarUsuario() {
        String usuario = txtUsuario.getText().trim();
        String cedula = txtCedula.getText().trim();
        String edad = txtEdad.getText().trim();
        String ruta = txtRuta.getText().trim();
        String registroPago = txtRegistroPago.getText().trim();

        if (usuario.isEmpty() || cedula.isEmpty() || edad.isEmpty() || ruta.isEmpty() || registroPago.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, completa todos los campos.", "Campos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Integer.parseInt(edad);
            Usuarios nuevoUsuario = new Usuarios(usuario, cedula, edad, ruta, registroPago);
            boolean guardado = repositorio.grabar(nuevoUsuario);

            if (guardado) {
                JOptionPane.showMessageDialog(this, "Usuario guardado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                limpiarCampos();
                if (alGuardar != null) {
                    alGuardar.run(); // Actualiza la tabla en TransporteVentana
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La edad debe ser un número entero.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error al guardar", JOptionPane.ERROR_MESSAGE);
        }
    }
}
