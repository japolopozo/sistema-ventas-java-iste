/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;

import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import conexion.Conexion;
import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import vista.InterFacturacion;

/**
 *
 * @author Jonathan Apolo Dj
 */
public class VentaPDF {

    private String nombreCliente;
    private String cedulaCliente;
    private String telefonoCliente;
    private String direccionCliente;
    private String correoCliente;

    private String fechaActual = "";
    private String nombreArchivoPDFVenta = "";

    //metodo para obtener datos clientes
    public void datosCliente(int idCliente) {

        Connection cn = Conexion.conectar();
        String sql = "select * from tb_cliente where idCliente='" + idCliente + "'";
        Statement st;
        try {
            st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                nombreCliente = rs.getString("nombre") + " " + rs.getString("Apellido");
                cedulaCliente = rs.getString("cedula");
                telefonoCliente = rs.getString("telefono");
                direccionCliente = rs.getString("direccion");
                correoCliente = rs.getString("correo");

            }
            //cn.close();

        } catch (SQLException e) {
            System.out.println("Error al obtener datos cliente" + e);

        }

    }

    //metodo para generar factura de venta
    public void generarFacturaPD() {
        try {
            Date date = new Date();
            fechaActual = new SimpleDateFormat("yyyy/MM/dd").format(date);
            //cambiar formato de la fecha
            String fechaNueva = "";
            
            for (int i = 0; i < fechaActual.length(); i++) {
                if (fechaActual.charAt(i) == '/') {
                    fechaNueva = fechaActual.replace("/", "_");
                }
                
            }

            nombreArchivoPDFVenta = "Venta_" + nombreCliente + "_" + fechaNueva + ".pdf";
            FileOutputStream archivo;
            File file = new File("src/pdf/" + nombreArchivoPDFVenta);
            archivo = new FileOutputStream(file);

            Document doc = new Document();
            PdfWriter.getInstance(doc, archivo);
            doc.open();

            Image img = Image.getInstance("src/img/ventas.png");

            Paragraph fecha = new Paragraph();

            Font negrita = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD, BaseColor.BLUE);

            fecha.add(Chunk.NEWLINE);//agregar nueva linea pdf

            fecha.add("Factura: 001" + " \nFecha: " + fechaActual + "\n\n");

            PdfPTable Encabezado = new PdfPTable(4);
            Encabezado.setWidthPercentage(100);

            Encabezado.getDefaultCell().setBorder(0);//quitar border tabla
            //tamaño de las celdas

            float[] ColumnaEncabezado = new float[]{20f, 30f, 70f, 40f};
            Encabezado.setWidths(ColumnaEncabezado);
            Encabezado.setHorizontalAlignment(Element.ALIGN_LEFT);

            //agregar celdad
            Encabezado.addCell(img);

            String ruc = "1720746658001";
            String nombre = "Inforsystem Solutions";
            String telefono = "0984439352";
            String direccion = "El Condado";
            String razon = "Jonathan Alexander Apolo Pozo";
            String correo = "japolo@inforsystemsolutions.com";

            Encabezado.addCell("");
            Encabezado.addCell("RUC: " + ruc + "\nNOMBRE: " + nombre + "\nTELEFONO: " + telefono + "\nDIRECCION: " + direccion + "\nRAZON SOCIAL: " + razon + "\nCORREO: " + correo);
            Encabezado.addCell(fecha);

            doc.add(Encabezado);

            //cuerpo
            Paragraph cliente = new Paragraph();

            cliente.add(Chunk.NEWLINE);
            cliente.add("Datos del cliente: \n\n");
            doc.add(cliente);

            //datos cliente
            PdfPTable tablaCliente = new PdfPTable(5);
            tablaCliente.setWidthPercentage(100);
            tablaCliente.getDefaultCell().setBorder(0);

            float[] ColumnaCliente = new float[]{20f, 25f, 16f, 25f, 25f};

            tablaCliente.setWidths(ColumnaCliente);
            tablaCliente.setHorizontalAlignment(Element.ALIGN_LEFT);
            PdfPCell cliente1 = new PdfPCell(new Phrase("CEDULA/RUC: ", negrita));
            PdfPCell cliente2 = new PdfPCell(new Phrase("NOMBRE: " , negrita));
            PdfPCell cliente3 = new PdfPCell(new Phrase("TELEFONO: " ,negrita));
            PdfPCell cliente4 = new PdfPCell(new Phrase("DIRECCION: " , negrita));
            PdfPCell cliente5 = new PdfPCell(new Phrase("CORREO: " , negrita));

            cliente1.setBorder(0);
            cliente2.setBorder(0);
            cliente3.setBorder(0);
            cliente4.setBorder(0);
            cliente5.setBorder(0);

            //agregar celdas ala tabla
            tablaCliente.addCell(cliente1);
            tablaCliente.addCell(cliente2);
            tablaCliente.addCell(cliente3);
            tablaCliente.addCell(cliente4);
            tablaCliente.addCell(cliente5);
            tablaCliente.addCell(cedulaCliente);
            tablaCliente.addCell(nombreCliente);
            tablaCliente.addCell(telefonoCliente);
            tablaCliente.addCell(direccionCliente);
            tablaCliente.addCell(correoCliente);



            doc.add(tablaCliente);

            //esopacio en blanco
            Paragraph espacio = new Paragraph();
            espacio.add(Chunk.NEWLINE);
            espacio.add("");
            espacio.setAlignment(Element.ALIGN_CENTER);

            //agregagar los productos
            PdfPTable tablaProducto = new PdfPTable(4);
            tablaProducto.setWidthPercentage(100);
            tablaProducto.getDefaultCell().setBorder(0);
            float[] ColumnaProducto = new float[]{15f, 50f, 15f, 20f};
            tablaProducto.setWidths(ColumnaProducto);
            tablaProducto.setHorizontalAlignment(Element.ALIGN_LEFT);

            PdfPCell producto1 = new PdfPCell(new Phrase("Cantidad", negrita));
            PdfPCell producto2 = new PdfPCell(new Phrase("Descripción", negrita));
            PdfPCell producto3 = new PdfPCell(new Phrase("Precio Unitario", negrita));
            PdfPCell producto4 = new PdfPCell(new Phrase("Precio Total", negrita));

            producto1.setBorder(0);
            producto2.setBorder(0);
            producto3.setBorder(0);
            producto4.setBorder(0);

            //agregar color al envabezado
            producto1.setBackgroundColor(BaseColor.LIGHT_GRAY);
            producto2.setBackgroundColor(BaseColor.LIGHT_GRAY);
            producto3.setBackgroundColor(BaseColor.LIGHT_GRAY);
            producto4.setBackgroundColor(BaseColor.LIGHT_GRAY);

            //añadir celda a la tabla
            tablaProducto.addCell(producto1);
            tablaProducto.addCell(producto2);
            tablaProducto.addCell(producto3);
            tablaProducto.addCell(producto4);

            for (int j = 0; j < InterFacturacion.jTable_productos.getRowCount(); j++) {
                String producto = InterFacturacion.jTable_productos.getValueAt(j, 1).toString();
                String cantidad = InterFacturacion.jTable_productos.getValueAt(j, 2).toString();
                String precio = InterFacturacion.jTable_productos.getValueAt(j, 3).toString();
                String total = InterFacturacion.jTable_productos.getValueAt(j, 7).toString();

                tablaProducto.addCell(cantidad);
                tablaProducto.addCell(producto);
                tablaProducto.addCell(precio);
                tablaProducto.addCell(total);

            }

            doc.add(tablaProducto);

            //total a pagar
            Paragraph info = new Paragraph();
            info.add(Chunk.NEWLINE);
            info.add("Total a pagar: " + InterFacturacion.txt_total_pagar.getText());

            info.setAlignment(Element.ALIGN_RIGHT);
            doc.add(info);

            //firma
            Paragraph firma = new Paragraph();
            firma.add(Chunk.NEWLINE);
            firma.add("Cancelación y firma\n\n");
            firma.add("__________________________");

            firma.setAlignment(Element.ALIGN_CENTER);
            doc.add(firma);

            //mensaje
            Paragraph mensaje = new Paragraph();
            mensaje.add(Chunk.NEWLINE);
            mensaje.add("¡Gracias por su compra!");

            mensaje.setAlignment(Element.ALIGN_CENTER);
            doc.add(mensaje);

            //cerrar documento y archivo
            doc.close();
            archivo.close();

            //abrir el documento al ser generado automaticamente
            Desktop.getDesktop().open(file);
                

            

        } catch (DocumentException | IOException e) {
            System.out.println("Error en" + e);

        }

    }

}
