package com.focusapp;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
public class Main extends JFrame {
    private final SesionDAO dao;
    private final JTextField actividad=new JTextField(), minutos=new JTextField("25"), fecha=new JTextField(LocalDate.now().toString());
    private final DefaultTableModel modelo=new DefaultTableModel(new String[]{"ID","Actividad","Minutos","Fecha"},0){public boolean isCellEditable(int fila,int columna){return false;}};
    private final JTable tabla=new JTable(modelo);
    public Main(SesionDAO dao){super("Focus App — Sesiones");this.dao=dao;setDefaultCloseOperation(EXIT_ON_CLOSE);setSize(720,420);setLocationRelativeTo(null);
        JPanel formulario=new JPanel(new GridLayout(2,3));for(String etiqueta:new String[]{"Actividad","Minutos","Fecha AAAA-MM-DD"})formulario.add(new JLabel(etiqueta));formulario.add(actividad);formulario.add(minutos);formulario.add(fecha);add(formulario,BorderLayout.NORTH);add(new JScrollPane(tabla));
        JPanel botones=new JPanel();boton(botones,"Registrar",()->{dao.insertar(leer(0));cargar();});boton(botones,"Consultar",this::cargar);boton(botones,"Actualizar",()->{if(!dao.actualizar(leer(id())))throw new IllegalStateException("No existe");cargar();});boton(botones,"Eliminar",()->{long seleccionado=id();if(JOptionPane.showConfirmDialog(this,"¿Eliminar sesión?","Confirmar",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){dao.eliminar(seleccionado);cargar();}});add(botones,BorderLayout.SOUTH);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);tabla.getSelectionModel().addListSelectionListener(e->{int fila=tabla.getSelectedRow();if(fila>=0){actividad.setText(modelo.getValueAt(fila,1).toString());minutos.setText(modelo.getValueAt(fila,2).toString());fecha.setText(modelo.getValueAt(fila,3).toString());}});ejecutar(this::cargar);
    }
    interface Accion{void realizar()throws Exception;}
    private void ejecutar(Accion accion){try{accion.realizar();}catch(Exception error){JOptionPane.showMessageDialog(this,error.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);}}
    private void boton(JPanel panel,String texto,Accion accion){JButton boton=new JButton(texto);boton.addActionListener(e->ejecutar(accion));panel.add(boton);}
    private long id(){int fila=tabla.getSelectedRow();if(fila<0)throw new IllegalArgumentException("Seleccione una sesión");return (Long)modelo.getValueAt(fila,0);}
    private Sesion leer(long id){return new Sesion(id,actividad.getText().trim(),Integer.parseInt(minutos.getText()),LocalDate.parse(fecha.getText()));}
    private void cargar()throws Exception{var sesiones=dao.consultar();modelo.setRowCount(0);for(Sesion sesion:sesiones)modelo.addRow(new Object[]{sesion.id(),sesion.actividad(),sesion.minutos(),sesion.fecha()});}
    public static void main(String[] args){SwingUtilities.invokeLater(()->{try{ConexionBD base=new ConexionBD("jdbc:sqlite:focusapp.db");base.inicializar();new Main(new SesionDAO(base)).setVisible(true);}catch(Exception error){JOptionPane.showMessageDialog(null,error.toString());}});}
}
