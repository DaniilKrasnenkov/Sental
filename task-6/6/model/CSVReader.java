package model;

import java.io.*;

public class CSVReader implements ReaderFrom{
    Shop shop;
    WareHouse wareHouse;

    public void readInOrder(String filePath){
        File file = new File(filePath);
        try(BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while((line=reader.readLine()) != null){

            }
            reader.read();
        }
        catch(IOException e){

        }
    }

    public void readInRequest(String filePath){

    }

    public void readInBook(String filePath){
        File file = new File(filePath);
        try(BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while((line=reader.readLine()) != null){
                String[] fields = line.split(";", -1);
                for (Book b:wareHouse.getBooks()){
                    b=new Book(fields[0], fields[1] , fields[2], Integer.parse(fields[3]),fields[5], fields[6]);
                }
            }
        }
        catch(IOException e){

        }
    }

}
