package com.postManager;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class PostManager {
    public static String serialize(Post post) {
        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(SerializationFeature.INDENT_OUTPUT, true);
        try {
            String json = mapper.writeValueAsString(post);
            return json;
        }catch (JsonProcessingException e){
            throw new RuntimeException(e);
        }
        }

    public static void writeSerializePostToFile(Path path, String json) throws IOException {
        Files.writeString(path, json);
    }
}

