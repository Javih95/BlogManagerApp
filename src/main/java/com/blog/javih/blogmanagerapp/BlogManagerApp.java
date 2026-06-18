package com.blog.javih.blogmanagerapp;

import com.blog.javih.blogmanagerapp.igu.PostCreator;
import com.blog.javih.blogmanagerapp.logica.Post;
import com.blog.javih.blogmanagerapp.logica.PostService;
import com.blog.javih.blogmanagerapp.persistencia.PostApiClient;
import java.util.List;
import javax.swing.SwingUtilities;

/**
 *
 * @author JaviH
 */
public class BlogManagerApp {

    public static void main(String[] args) {
        PostApiClient apiClient = new PostApiClient();
        PostService postService = new PostService(apiClient);


    SwingUtilities.invokeLater ( 
        () -> {
            PostCreator ventana = new PostCreator(postService);
        ventana.setVisible(true);
    }

);
    }
}
