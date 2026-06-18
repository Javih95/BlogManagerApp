package com.blog.javih.blogmanagerapp.logica;

import com.blog.javih.blogmanagerapp.persistencia.PostApiClient;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author JaviH
 */
public class PostService {

    private final PostApiClient apiClient;

    public PostService(PostApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public List<Post> getAllPosts() {
        return apiClient.getAllPosts();
    }

    public Post getPostById() {
        return null;
    }

    public Post createPost(Post post) {
        return apiClient.createPost(post);
    }

    public Post updatePost(String id, Post post) {
        return apiClient.updatePost(id, post);
    }

    public void deletePost(String id) {
        apiClient.deletePost(id);
    }

    public String uploadImage(File file) {
        return apiClient.uploadImage(file);
    }
}
