package Jc.presentacion;

import Jc.dominio.*;
import Jc.infraestructura.UsuarioRepositorio;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TransporteVentana extends JFrame implements TransporteSalida {

    private UsuarioRepositorio usuarioRepositorio;
    private DefaultTableModel modUsuarios;

    // Constructor vacío
    public TransporteVentana() {
        configurarVentana();
    }

    // Constructor con repositorio
    public TransporteVentana(UsuarioRepositorio usuarioRepositorio) {
        this.usuarioRepositorio = usuarioRepositorio;
        configurarVentana();
    }

    // Método setter para asignar el repositorio desde App.java
    public void setUsuarioRepositorio(UsuarioRepositorio usuarioRepositorio) {
        this.usuarioRepositorio = usuarioRepositorio;
    }

    private void configurarVentana() {
        setTitle("Sistema de Gestión de Transporte Escolar");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    @Override
    public void mostrar(
        List<Usuarios> usuarios,
        List<Institucion> instituciones,
        List<Ruta> rutas,
        List<Asistencia> asistencias,
        List<Contrato_pago> contratos
    ) {
        JTabbedPane pestanas = new JTabbedPane();

        // 1. Pestaña Usuarios (Tabla + Botón Nuevo Usuario)
        JPanel panelUsuarios = new JPanel(new BorderLayout(5, 5));
        modUsuarios = new DefaultTableModel(new String[]{"Usuario", "Cédula", "Edad", "Ruta", "Pago"}, 0);
        cargarFilasUsuarios(usuarios);

        JPanel panelSuperiorUsuarios = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnNuevoUsuario = new JButton("Nuevo Usuario");
        btnNuevoUsuario.addActionListener(e -> abrirFormularioUsuario());
        panelSuperiorUsuarios.add(btnNuevoUsuario);

        panelUsuarios.add(panelSuperiorUsuarios, BorderLayout.NORTH);
        panelUsuarios.add(new JScrollPane(new JTable(modUsuarios)), BorderLayout.CENTER);
        pestanas.addTab("Usuarios", panelUsuarios);

        // 2. Tabla Instituciones
        DefaultTableModel modInst = new DefaultTableModel(new String[]{"Institución", "Cédula Usuario", "Inicio", "Destino Final", "Horario"}, 0);
        for (Institucion i : instituciones) {
            modInst.addRow(new Object[]{i.getInstitucion(), i.getCedula_usuario(), i.getDestino_inicio(), i.getDestino_final(), i.getHorario()});
        }
        pestanas.addTab("Instituciones", new JScrollPane(new JTable(modInst)));

        // 3. Tabla Rutas
        DefaultTableModel modRutas = new DefaultTableModel(new String[]{"Código", "Nombre Ruta", "Inicio", "Destino Final", "Horario"}, 0);
        for (Ruta r : rutas) {
            modRutas.addRow(new Object[]{r.getCodigo_ruta(), r.getNombre_ruta(), r.getDestino_inicio(), r.getDestino_final(), r.getHorario()});
        }
        pestanas.addTab("Rutas", new JScrollPane(new JTable(modRutas)));

        // 4. Tabla Asistencia
        DefaultTableModel modAsis = new DefaultTableModel(new String[]{"Cédula", "Código Ruta", "Fecha", "Hora Abordaje", "Estado"}, 0);
        for (Asistencia a : asistencias) {
            modAsis.addRow(new Object[]{a.getCedula_usuario(), a.getCodigo_ruta(), a.getFecha(), a.getHora_abordaje(), a.getEstado()});
        }
        pestanas.addTab("Asistencia", new JScrollPane(new JTable(modAsis)));

        // 5. Tabla Contratos y Pagos
        DefaultTableModel modPagos = new DefaultTableModel(new String[]{"Contrato", "Cédula", "Monto Mensual", "Fecha Pago", "Estado"}, 0);
        for (Contrato_pago c : contratos) {
            modPagos.addRow(new Object[]{c.getNumero_contrato(), c.getCedula_usuario(), c.getMonto_mensual(), c.getFecha_pago(), c.getEstado_pago()});
        }
        pestanas.addTab("Contratos y Pagos", new JScrollPane(new JTable(modPagos)));

        add(pestanas);
        setVisible(true);
    }

    private void cargarFilasUsuarios(List<Usuarios> usuarios) {
        modUsuarios.setRowCount(0);
        for (Usuarios u : usuarios) {
            modUsuarios.addRow(new Object[]{u.getUsuario(), u.getCedula(), u.getEdad(), u.getRuta(), u.getRegistro_de_pago()});
        }
    }

    public void refrescarTablaUsuarios() {
        if (usuarioRepositorio != null) {
            cargarFilasUsuarios(usuarioRepositorio.getAll());
        }
    }

    private void abrirFormularioUsuario() {
        if (usuarioRepositorio == null) {
            JOptionPane.showMessageDialog(this, "No se ha configurado el repositorio de usuarios en TransporteVentana.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        FrmUsuarios frm = new FrmUsuarios(usuarioRepositorio, this::refrescarTablaUsuarios);
        frm.setVisible(true);
    }
}
