package service;

import com.google.gson.Gson;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ViaCepService {

    public static Endereco buscarCep(String cep) {

        try {

            URL url = java.net.URI.create("https://viacep.com.br/ws/" + cep + "/json/").toURL();

            HttpURLConnection conn =
                    (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");

            BufferedReader in =
                    new BufferedReader(
                            new InputStreamReader(conn.getInputStream())
                    );

            StringBuilder response = new StringBuilder();

            String inputLine;

            while((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }

            in.close();

            Gson gson = new Gson();

            return gson.fromJson(response.toString(), Endereco.class);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}