package vehiclerental;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;

public final class FileManager {
    public static final String DEFAULT_FILE = "rental_data.dat";
    private FileManager() { }
    public static void saveAll(RentalManager manager, String filename) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            // Write the collections in one stream so Rental keeps references to the original Vehicle and Customer objects.
            out.writeObject(manager.vehiclesForStorage());
            out.writeObject(manager.customersForStorage());
            out.writeObject(manager.rentalsForStorage());
            out.writeInt(manager.getRentalCounter());
        }
    }
    @SuppressWarnings("unchecked")
    public static void loadAll(RentalManager manager, String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            ArrayList<Vehicle> vehicles = (ArrayList<Vehicle>) in.readObject();
            HashMap<String, Customer> customers = (HashMap<String, Customer>) in.readObject();
            ArrayList<Rental> rentals = (ArrayList<Rental>) in.readObject();
            int counter = in.readInt();
            manager.restoreData(vehicles, customers, rentals, counter);
        }
    }
}
