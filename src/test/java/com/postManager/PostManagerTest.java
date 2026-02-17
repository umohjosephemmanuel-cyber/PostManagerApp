package com.postManager;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;
//import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PostManagerTest {


    @Test
    void testCanSerializePost(){
        Post post = new Post();
        post.setId(1);
        post.setPostId(1000);
        post.setEmail("kemi@email.com");
        post.setBody("This is my first post");
        post.setAuthor("kemi");

        String json = PostManager.serialize(post);
        assertNotNull(json);
        String expected = """
               {
                 "id" : 1,
                 "postId" : 0,
                 "email" : "kemi@email.com",
                 "body" : "This is my first post",
                 "author" : "kemi"
               }""";

        assertEquals(expected, json);
    }

@Test
    void writeSerializedPostToJsonFile() throws IOException {
  Post  post = new Post();
    post.setId(1);
    post.setPostId(1000);
    post.setAuthor("kemi");
    post.setBody("This is my first post");
    post.setEmail("Kemi@email.com");
    String json = PostManager.serialize(post);
    String FileLocation = "/home/collins/IdeaProjects/postManagerApp/src/main/java/output";
    String fileName = "post.json";
    Path path = Path.of(FileLocation, fileName);
    PostManager.writeSerializePostToFile(path,json);
    String dataFromFile = Files.readString(path);

    assertEquals(json, dataFromFile);
    assertNotNull(path);

    }

}

