package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Scanner;

public class ClientDemo
{
	public static void main(String args[])
	{
		ClientDemo client = new ClientDemo();
		client.addVehicle();
		//client.updateVehicle();
	}

    public void addVehicle()
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();

        Session session = sf.openSession();

        Vehicle vehicle = new Vehicle();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Vehicle NAME:");
        String vname = sc.next();
        System.out.println("Enter Vehicle DESCRIPTION:");
        String vdesc = sc.next();
        System.out.println("Enter Vehicle DATE:");
        String vdate = sc.next();
        System.out.println("Enter Vehicle STATUS:");
        String vstatus = sc.next();

        vehicle.setName(vname);
        vehicle.setDescription(vdesc);
        vehicle.setDate(vdate);
        vehicle.setStatus(vstatus);

        Transaction t = session.beginTransaction();

        session.persist(vehicle);

        t.commit();

        System.out.println("Vehicle Inserted Successfully");

        session.close();
        sf.close();
    }

    public void updateVehicle()
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();

        Session session = sf.openSession();

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Vehicle ID:");
        int id = sc.nextInt();

        Vehicle v = session.find(Vehicle.class, id);

        Transaction t = session.beginTransaction();

        if(v != null)
        {
            System.out.println("Enter Vehicle Name:");
            String name = sc.next();

            System.out.println("Enter Vehicle Status:");
            String status = sc.next();

            v.setName(name);
            v.setStatus(status);

            t.commit();

            System.out.println("Vehicle Record Updated Successfully");
        }
        else
        {
            System.out.println("Vehicle ID Not Found to Update");
        }

        session.close();
        sf.close();
    }

 
}