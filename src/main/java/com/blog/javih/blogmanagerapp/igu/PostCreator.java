/*
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
*/
package com.blog.javih.blogmanagerapp.igu;

import com.blog.javih.blogmanagerapp.logica.Post;
import com.blog.javih.blogmanagerapp.logica.PostService;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.HeadlessException;
import java.awt.Image;
import java.awt.Insets;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class PostCreator extends JFrame {

    private PostService postService;
    private JTextField txtTitulo;
    private JTextField txtAutor;
    private JTextField txtImagen;
    private JTextField txtTags;

    private JTextArea txtContenido;

    private JCheckBox chkDestacado;

    private JButton btnNuevo;
    private JButton btnGuardar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnExaminar;

    private JTable tablaPosts;
    private DefaultTableModel modeloTabla;
    private List<Post> posts;

    private JLabel lblPreview;

    public PostCreator(PostService postService) {
        this.postService = postService;
        initComponents();
        configurarVentana();
        cargarPosts();
    }

    private void configurarVentana() {
        setTitle("Blog Manager");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void initComponents() {

        // ===== FORMULARIO =====
        txtTitulo = new JTextField(30);
        txtAutor = new JTextField(30);
        txtImagen = new JTextField(30);
        txtTags = new JTextField(30);

        txtContenido = new JTextArea(12, 30);
        txtContenido.setLineWrap(true);
        txtContenido.setWrapStyleWord(true);

        chkDestacado = new JCheckBox("Post destacado");

        btnNuevo = new JButton("Nuevo");
        btnGuardar = new JButton("Guardar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnExaminar = new JButton("Examinar");

        // ===== TABLA =====
        modeloTabla = new DefaultTableModel(
                new Object[]{"Título", "Autor", "Destacado"},
                0
        );

        tablaPosts = new JTable(modeloTabla);

        JScrollPane scrollTabla = new JScrollPane(tablaPosts);
        scrollTabla.setPreferredSize(new Dimension(400, 600));

        // ===== PANEL FORMULARIO =====
        JPanel panelFormulario = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int fila = 0;

        gbc.gridx = 0;
        gbc.gridy = fila;
        panelFormulario.add(new JLabel("Título:"), gbc);

        gbc.gridx = 1;
        panelFormulario.add(txtTitulo, gbc);

        fila++;

        gbc.gridx = 0;
        gbc.gridy = fila;
        panelFormulario.add(new JLabel("Autor:"), gbc);

        gbc.gridx = 1;
        panelFormulario.add(txtAutor, gbc);

        fila++;

        gbc.gridx = 0;
        gbc.gridy = fila;
        panelFormulario.add(new JLabel("Imagen:"), gbc);

        gbc.gridx = 1;
        panelFormulario.add(txtImagen, gbc);

        gbc.gridx = 2;
        panelFormulario.add(btnExaminar, gbc);

        fila++;

        gbc.gridx = 0;
        gbc.gridy = fila;
        panelFormulario.add(new JLabel("Tags:"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 2;
        panelFormulario.add(txtTags, gbc);

        fila++;

        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.gridwidth = 3;
        panelFormulario.add(chkDestacado, gbc);

        fila++;

        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.gridwidth = 3;
        panelFormulario.add(new JLabel("Contenido:"), gbc);

        fila++;

        gbc.gridy = fila;
        JScrollPane scrollContenido = new JScrollPane(txtContenido);
        panelFormulario.add(scrollContenido, gbc);

        fila++;
        fila++;

        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.gridwidth = 3;

        panelFormulario.add(
                new JLabel("Vista previa:"),
                gbc
        );

        fila++;

        gbc.gridy = fila;

        lblPreview = new JLabel();
        lblPreview.setPreferredSize(
                new Dimension(250, 150)
        );

        panelFormulario.add(
                lblPreview,
                gbc
        );
        fila++;
        JPanel panelBotones = new JPanel();

        panelBotones.add(btnNuevo);
        panelBotones.add(btnGuardar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);

        gbc.gridy = fila;
        panelFormulario.add(panelBotones, gbc);

        // ===== SPLIT =====
        JSplitPane splitPane = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                scrollTabla,
                panelFormulario
        );

        splitPane.setDividerLocation(450);

        setLayout(new BorderLayout());
        add(splitPane, BorderLayout.CENTER);

        // ===== EVENTOS =====
        btnExaminar.addActionListener(e -> seleccionarImagen());

        btnNuevo.addActionListener(e -> limpiarFormulario());

        btnGuardar.addActionListener(e -> guardarPost());

        btnEliminar.addActionListener(e -> eliminarPostSeleccionado());
        btnActualizar.addActionListener(
                e -> actualizarPost()
        );
        tablaPosts.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarPostSeleccionado();
            }
        });

    }

    private void seleccionarImagen() {

        JFileChooser chooser
                = new JFileChooser();

        int resultado
                = chooser.showOpenDialog(this);

        if (resultado
                == JFileChooser.APPROVE_OPTION) {

            try {

                File archivo
                        = chooser.getSelectedFile();

                String imageUrl
                        = postService.uploadImage(
                                archivo
                        );

                txtImagen.setText(
                        imageUrl
                );

                mostrarPreview(
                        imageUrl
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Imagen subida correctamente"
                );

            } catch (HeadlessException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Error subiendo imagen: "
                        + e.getMessage()
                );
            }
        }
    }

    private void guardarPost() {

        try {

            Post post = obtenerPostFormulario();
            post.setCoverImage(txtImagen.getText());
            postService.createPost(post);

            JOptionPane.showMessageDialog(
                    this,
                    "Post creado correctamente"
            );

            cargarPosts();
            limpiarFormulario();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error al crear post: "
                    + e.getMessage()
            );
        }
    }

    private Post obtenerPostFormulario() {

        Post post = new Post();

        post.setTitle(txtTitulo.getText());
        post.setAuthor(txtAutor.getText());
        post.setContent(txtContenido.getText());
        post.setCoverImage(txtImagen.getText());

        post.setTags(
                Arrays.asList(
                        txtTags.getText().split(",")
                )
        );

        post.setDestacado(
                chkDestacado.isSelected()
        );

        return post;
    }

    private void limpiarFormulario() {

        txtTitulo.setText("");
        txtAutor.setText("");
        txtImagen.setText("");
        txtTags.setText("");
        txtContenido.setText("");
        chkDestacado.setSelected(false);
        lblPreview.setIcon(null);
        tablaPosts.clearSelection();
    }

    private void cargarPostSeleccionado() {

        int fila = tablaPosts.getSelectedRow();

        if (fila == -1 || posts == null) {
            return;
        }

        Post post = posts.get(fila);

        txtTitulo.setText(post.getTitle());

        txtAutor.setText(post.getAuthor());

        txtContenido.setText(post.getContent());

        txtImagen.setText(
                post.getCoverImage() != null
                ? post.getCoverImage()
                : ""
        );

        chkDestacado.setSelected(
                post.isDestacado()
        );

        if (post.getTags() != null) {

            txtTags.setText(
                    String.join(", ", post.getTags())
            );

        } else {

            txtTags.setText("");
        }
        if (post.getCoverImage() != null
                && !post.getCoverImage().isBlank()) {

            mostrarPreview(
                    post.getCoverImage()
            );

        } else {

            lblPreview.setIcon(null);
        }
    }

    private Post obtenerPostSeleccionado() {

        int fila = tablaPosts.getSelectedRow();

        if (fila == -1) {
            return null;
        }

        return posts.get(fila);
    }

    private void actualizarPost() {

        Post seleccionado = obtenerPostSeleccionado();

        if (seleccionado == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un post"
            );

            return;
        }

        Post postActualizado = obtenerPostFormulario();

        postActualizado.setId(
                seleccionado.getId()
        );
        postActualizado.setCreatedAt(
                seleccionado.getCreatedAt()
        );
        Post resultado = postService.updatePost(
                seleccionado.getId(),
                postActualizado
        );

        JOptionPane.showMessageDialog(
                this,
                "Post actualizado correctamente" + resultado.toString()
        );

        cargarPosts();
    }

    private void eliminarPostSeleccionado() {

        int fila = tablaPosts.getSelectedRow();

        if (fila == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un post"
            );

            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Eliminar este post?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            Post post = posts.get(fila);

            postService.deletePost(
                    post.getId()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Post eliminado correctamente"
            );

            cargarPosts();
            limpiarFormulario();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error eliminando post: "
                    + e.getMessage()
            );
        }
    }

    private void mostrarPreview(String ruta) {

        try {

            Image imagen;

            if (ruta.startsWith("http")) {

                imagen
                        = javax.imageio.ImageIO.read(
                                new java.net.URL(ruta)
                        );

            } else {

                imagen
                        = new ImageIcon(ruta)
                                .getImage();
            }

            Image escalada
                    = imagen.getScaledInstance(
                            250,
                            150,
                            Image.SCALE_SMOOTH
                    );

            lblPreview.setIcon(
                    new ImageIcon(escalada)
            );

        } catch (IOException e) {

            lblPreview.setIcon(null);
        }
    }

    private void cargarPosts() {

        try {

            modeloTabla.setRowCount(0);

            posts = postService.getAllPosts();

            for (Post post : posts) {

                modeloTabla.addRow(new Object[]{
                    post.getTitle(),
                    post.getAuthor(),
                    post.isDestacado()
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error cargando posts: " + e.getMessage()
            );
        }
    }
}
