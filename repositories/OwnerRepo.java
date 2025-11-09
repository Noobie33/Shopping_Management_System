package repositories;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import entities.Owner;
import interfaces.IOwnerRepo;

public class OwnerRepo implements IOwnerRepo {

    public void addOwner(Owner o) {
        Owner[] ownerList = this.getAllOwner();
        for (int i = 0; i < ownerList.length; i++) {
            if (ownerList[i] == null) {
                ownerList[i] = o;
                break;
            }
        }
        this.write(ownerList);
    }

    public void removeOwner(String key) {
        Owner[] ownerList = this.getAllOwner();
        for (int i = 0; i < ownerList.length; i++) {
            if (ownerList[i] != null) {
                if (ownerList[i].getUserId().equals(key)) {
                    ownerList[i] = null;
                    break;
                }
            }
        }
        this.write(ownerList);
    }

    public void updateOwner(Owner o) {
        Owner[] ownerList = this.getAllOwner();
        for (int i = 0; i < ownerList.length; i++) {
            if (ownerList[i] != null) {
                if (ownerList[i].getUserId().equals(o.getUserId())) {
                    ownerList[i] = o;
                    break;
                }
            }
        }
        this.write(ownerList);
    }

    public Owner searchOwnerByUserId(String id) {
        Owner[] ownerList = this.getAllOwner();
        for (Owner owner : ownerList) {
            if (owner != null) {
                if (owner.getUserId().equals(id)) {
                    return owner;
                }
            }
        }
        return null;
    }

    public Owner[] getAllOwner() {
        try {
            File file = new File("repositories/data/owner.txt");
            Scanner scanner = new Scanner(file);
            Owner[] ownerList = new Owner[100];
            int i = 0;
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (!line.isEmpty()) {
                    Owner owner = Owner.fromString(line);
                    ownerList[i++] = owner;
                }
            }
            scanner.close();
            return ownerList;
        } catch (IOException e) {
            e.printStackTrace();
            return new Owner[0];
        }
    }

    private void write(Owner[] ownerList) {
        try {
            FileWriter writer = new FileWriter("repositories/data/owner.txt");
            for (Owner owner : ownerList) {
                if (owner != null) {
                    writer.write(owner.toString() + "\n");
                }
            }
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
