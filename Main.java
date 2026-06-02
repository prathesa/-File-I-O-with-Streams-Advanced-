package Day5;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Main
{
    public static void main(String[] args)
    {
        ArrayList<Employee> employees =
                new ArrayList<Employee>();

        employees.add(new Employee(101,"Prathesa","AI&DS",75000));
        employees.add(new Employee(102,"Rahul","CSE",68000));
        employees.add(new Employee(103,"Divya","ECE",82000));
        employees.add(new Employee(104,"Arun","IT",56000));
        employees.add(new Employee(105,"Kavin","AI&DS",92000));
        employees.add(new Employee(106,"Meena","CSE",71000));
        employees.add(new Employee(107,"Harini","ECE",88000));
        employees.add(new Employee(108,"Vijay","IT",47000));

        // ================= BYTE STREAM FILE WRITE =================
        try
        {
            FileOutputStream fos =
                    new FileOutputStream("employee.dat");

            BufferedOutputStream bos =
                    new BufferedOutputStream(fos);

            ObjectOutputStream oos =
                    new ObjectOutputStream(bos);

            oos.writeObject(employees);

            oos.close();
            bos.close();
            fos.close();

            System.out.println(
                    "Binary file written using streams");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }

        // ================= BYTE STREAM FILE READ =================
        System.out.println(
                "\n===== READING BINARY FILE =====");

        try
        {
            FileInputStream fis =
                    new FileInputStream("employee.dat");

            BufferedInputStream bis =
                    new BufferedInputStream(fis);

            ObjectInputStream ois =
                    new ObjectInputStream(bis);

            ArrayList<Employee> list =
                    (ArrayList<Employee>) ois.readObject();

            for(Employee e : list)
            {
                e.display();
            }

            ois.close();
            bis.close();
            fis.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }

        // ================= CHARACTER STREAM =================
        try
        {
            BufferedWriter writer =
                    Files.newBufferedWriter(
                            Paths.get("employee.txt"));

            for(Employee e : employees)
            {
                writer.write(
                        e.id + "," +
                        e.name + "," +
                        e.department + "," +
                        e.salary);

                writer.newLine();
            }

            writer.close();

            System.out.println(
                    "\nText file written using NIO streams");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }

        // ================= CHARACTER STREAM READ =================
        System.out.println(
                "\n===== TEXT FILE CONTENT =====");

        try
        {
            Files.lines(Paths.get("employee.txt"))
                    .forEach(System.out::println);
        }
        catch(Exception e)
        {
            System.out.println(e);
        }

        // ================= BUFFERED READER STREAM =================
        System.out.println(
                "\n===== BUFFERED READER OUTPUT =====");

        try
        {
            BufferedReader br =
                    Files.newBufferedReader(
                            Paths.get("employee.txt"));

            String line;

            while((line = br.readLine()) != null)
            {
                System.out.println(line);
            }

            br.close();
        }
        catch(Exception e)
        {
            System.out.println(e);
        }

        // ================= FILE METRICS =================
        try
        {
            Path path = Paths.get("employee.txt");

            System.out.println(
                    "\n===== FILE METRICS =====");

            System.out.println(
                    "Exists : " + Files.exists(path));

            System.out.println(
                    "Size   : " + Files.size(path) + " bytes");

            System.out.println(
                    "Path   : " + path.toAbsolutePath());
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}