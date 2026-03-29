package com.kush.corejava.serializable;
/*//Serialization is marker interface used in java to give run time object info to JVM.
 *
 *  Serialization in Java is the process of converting an object into a stream of bytes,
 *  allowing the object to be saved to a file, sent over a network, or stored in a database.
 *  This enables the object's state to be persisted or transferred across different execution
 *  environments.
 */

import java.io.*;
import java.util.ArrayList;
import java.util.List;

class Student implements Serializable {
    private int id;
    private String name;
    private String colName;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Student(int id, String name, String colName) {
        super();
        this.id = id;
        this.name = name;
        this.colName = colName;
    }

    public String getColName() {
        return colName;
    }

    public void setColName(String colName) {
        this.colName = colName;
    }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", colName=" + colName + "]";
    }
}

public class SerializableClass {
    List<Student> list;

    public SerializableClass() {
        list = new ArrayList<>();
        list.add(new Student(1, "Kushagra", "akgec"));
        list.add(new Student(2, "amit", "vit"));
        list.add(new Student(3, "mukul", "nit"));

    }

    void writeObject() throws FileNotFoundException, IOException {
        FileOutputStream fos = new FileOutputStream("C:\\temp\\serialize.txt");
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(new Student(34, "Sandy", "Agra college"));
        //oos.writeObject(list);
        oos.flush();
        oos.close();
        fos.close();
    }

    void readObject() throws FileNotFoundException, IOException, ClassNotFoundException {
        FileInputStream fis = new FileInputStream("C:\\temp\\serialize.txt");
        ObjectInputStream ois = new ObjectInputStream(fis);
        Student s = (Student) ois.readObject();
        System.out.println(s);
    }

    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
        SerializableClass sc = new SerializableClass();
        sc.writeObject();
        sc.readObject();
        System.out.println("Program finished..");
    }
}
