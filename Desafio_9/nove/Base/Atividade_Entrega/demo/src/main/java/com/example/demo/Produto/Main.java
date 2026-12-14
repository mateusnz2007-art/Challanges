package com.example.demo.Produto;

import com.example.demo.Produto.Produto;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Main {
    public static void main(String[] args) { // press play here to run this class //
        try {
            Produto produto = new Produto(1L, "Gamer Keyboard", 199.90);


            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writeValueAsString(produto);


            System.out.println(json);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
