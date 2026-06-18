package com.blog.javih.blogmanagerapp.persistencia;

import com.blog.javih.blogmanagerapp.logica.Post;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

/**
 *
 * @author JaviH
 */
public class PostApiClient {

    private final String BASE_URL
            = "https://blog-backend-yvk6.onrender.com/posts";

    private final ObjectMapper mapper;

    public PostApiClient() {

        mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());

    }

    public List<Post> getAllPosts() {

        try {

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL))
                    .GET()
                    .build();

            HttpResponse<String> response
                    = client.send(
                            request,
                            HttpResponse.BodyHandlers.ofString()
                    );

            return mapper.readValue(
                    response.body(),
                    new TypeReference<List<Post>>() {
            }
            );

        } catch (IOException | InterruptedException e) {

            throw new RuntimeException(
                    "Error obteniendo posts",
                    e
            );
        }
    }

    public Post getPostById() {
        return null;
    }

    public Post createPost(Post post) {

        try {

            String json = mapper.writeValueAsString(post);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpClient client = HttpClient.newHttpClient();

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            if (response.statusCode() != 201) {

                throw new RuntimeException(
                        "Error API: " + response.body()
                );
            }

            return mapper.readValue(
                    response.body(),
                    Post.class
            );

        } catch (IOException | InterruptedException | RuntimeException e) {

            throw new RuntimeException(
                    "Error creando post",
                    e
            );
        }
    }

    public Post updatePost(String id, Post post) {

        try {

            String json = mapper.writeValueAsString(post);
            System.out.println("ID: " + id);
            System.out.println(json);
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/" + id))
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpClient client = HttpClient.newHttpClient();

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );
            System.out.println("Status: " + response.statusCode());
            System.out.println("Response: " + response.body());
            System.out.println("editado");
            return mapper.readValue(
                    response.body(),
                    Post.class
            );

        } catch (IOException | InterruptedException e) {

            throw new RuntimeException(
                    "Error actualizando post",
                    e
            );
        }
    }

    public void deletePost(String id) {

        try {

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/" + id))
                    .DELETE()
                    .build();

            HttpClient client = HttpClient.newHttpClient();

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            if (response.statusCode() != 200) {

                throw new RuntimeException(
                        "Error API: " + response.body()
                );
            }

        } catch (Exception e) {

            throw new RuntimeException(
                    "Error eliminando post",
                    e
            );
        }
    }

    public String obtenerJsonCrudo() {

        try {

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL))
                    .GET()
                    .build();

            HttpResponse<String> response
                    = client.send(
                            request,
                            HttpResponse.BodyHandlers.ofString()
                    );

            return response.body();

        } catch (IOException | InterruptedException e) {

            throw new RuntimeException(e);
        }
    }

    public String uploadImage(File file) {

        try {

            String boundary
                    = "----JavaBoundary"
                    + System.currentTimeMillis();

            byte[] fileBytes
                    = java.nio.file.Files.readAllBytes(
                            file.toPath()
                    );

            String partHeader
                    = "--" + boundary + "\r\n"
                    + "Content-Disposition: form-data; "
                    + "name=\"image\"; "
                    + "filename=\"" + file.getName() + "\"\r\n"
                    + "Content-Type: image/jpeg\r\n\r\n";

            String endBoundary
                    = "\r\n--" + boundary + "--\r\n";

            java.io.ByteArrayOutputStream baos
                    = new java.io.ByteArrayOutputStream();

            baos.write(partHeader.getBytes());
            baos.write(fileBytes);
            baos.write(endBoundary.getBytes());

            HttpRequest request
                    = HttpRequest.newBuilder()
                            .uri(
                                    URI.create(
                                            "https://blog-backend-yvk6.onrender.com/upload"
                                    )
                            )
                            .header(
                                    "Content-Type",
                                    "multipart/form-data; boundary=" + boundary
                            )
                            .POST(
                                    HttpRequest.BodyPublishers.ofByteArray(
                                            baos.toByteArray()
                                    )
                            )
                            .build();

            HttpClient client
                    = HttpClient.newHttpClient();

            HttpResponse<String> response
                    = client.send(
                            request,
                            HttpResponse.BodyHandlers.ofString()
                    );

            System.out.println(response.body());

            UploadResponse uploadResponse
                    = mapper.readValue(
                            response.body(),
                            UploadResponse.class
                    );

            return uploadResponse.getUrl();

        } catch (IOException | InterruptedException e) {

            throw new RuntimeException(
                    "Error subiendo imagen",
                    e
            );
        }
    }
}
