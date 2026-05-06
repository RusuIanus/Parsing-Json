package my.first.httpprogram;

import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.client.methods.CloseableHttpResponse;

import com.thoughtworks.xstream.XStream;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.BufferedReader;
import java.io.InputStreamReader;

import my.first.httpprogram.dto.*;

public class Main {

    public static void main(String[] args) {

        try {

            String url = PropertyReader.get("bnmUrl");

            String xml;

            try (CloseableHttpClient client = HttpClients.createDefault();
                 CloseableHttpResponse response = client.execute(new HttpGet(url));
                 BufferedReader reader = new BufferedReader(
                         new InputStreamReader(response.getEntity().getContent())
                 )) {

                StringBuilder full = new StringBuilder();
                String line;

                while ((line = reader.readLine()) != null) {
                    full.append(line);
                }

                xml = full.toString();
            }

            System.out.println("XML received\n");

            XStream x = new XStream();
            x.allowTypesByWildcard(new String[]{"my.first.httpprogram.dto.*"});
            x.processAnnotations(ValCurs.class);
            x.processAnnotations(Valute.class);

            ValCurs curs = (ValCurs) x.fromXML(xml);

            for (Valute v : curs.getValute()) {
                System.out.println(v.getCharCode() + " -> " + v.getValue());
            }

            ObjectMapper mapper = new ObjectMapper();
            mapper.enable(SerializationFeature.INDENT_OUTPUT);

            String json = mapper.writeValueAsString(curs);

            System.out.println("\nJSON:\n" + json);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
