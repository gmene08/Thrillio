package com.semanticsquare.thrillio.util;

import java.io.*;
import java.util.List;

public class IOUtil {
    public static void read(List<String> data, String fileName) {
        try(BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(fileName), "UTF-8"))) {
            String line ;
            while ((line = br.readLine()) != null){
                data.add(line);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String read(InputStream in) {
        StringBuilder text = new StringBuilder();

        try(BufferedReader br = new BufferedReader(new InputStreamReader(in, "UTF-8"))) {
            int count =0;
            String line ;
            while ((line = br.readLine()) != null){
                text.append(line + "\n");
            }
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return text.toString();
    }

    public static void write(String webpage, long id) {
        try(BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream("C:/Users/User/Desktop/JavaCourse/Projeto/thrillio/pages/" + String.valueOf(id) + ".html"), "UTF-8"))) {
            writer.write(webpage);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
