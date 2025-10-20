import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel principal;
    private JTabbedPane tabbedPane1;
    private JTextField txtPlaca;
    private JTextField txtModelo;
    private JComboBox cboMarca;
    private JSpinner spAnio;
    private JButton btnAgregar;
    private JButton btnReset;
    private JTextArea txtListado;
    private JButton btnListar;
    private JButton btnPagar;
    private JLabel lblPago;
    private JComboBox cboBuscarMarcas;
    private JTextArea txtMostrar;
    private JButton btnBuscar;

    private ColaAutos autos= new ColaAutos();

    public Ventana(){
        spAnio.setModel(new SpinnerNumberModel(2025, 1950, 2026, 1));

        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtPlaca.setText(" ");
                txtModelo.setText(" ");
                cboMarca.setSelectedIndex(0);
            }
        });

        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String placa= txtPlaca.getText();
                String marca= cboMarca.getSelectedItem().toString();
                String modelo= txtModelo.getText();
                int anio= Integer.parseInt(spAnio.getValue().toString());

                Auto a= new Auto(placa, modelo, marca, anio);
                autos.encolar(a);
                JOptionPane.showMessageDialog(null, "El auto se agregó correctamente.");
            }
        });
        btnListar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtListado.setText(autos.toString());
            }
        });
        btnPagar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Auto actual = autos.desencolar();
                    float pago = 0;
                    if (actual.getAnio() >= 2000) {
                        pago = 50.49f;
                    } else {
                        pago = 120.99f;
                    }

                    lblPago.setText("Por el " +actual.toString()+ "se debe pagar $" +pago);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, ex.getMessage());
                }
            }
        });

        btnBuscar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String marca= cboBuscarMarcas.getSelectedItem().toString();
                try{
                    for (Auto auto:autos){
                        Auto actual = autos.desencolar();
                        String buscar= actual.getMarca();
                    }
                }

            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
