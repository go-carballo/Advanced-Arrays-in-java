package com.timbuchalka;

import java.util.ArrayList;

public class MobilePhone {
    private final String myNumber;
    private final ArrayList<Contact> contacts;

    public MobilePhone(String myNumber) {
        this.myNumber = myNumber;
        this.contacts = new ArrayList<>();
    }

    public boolean addNewContact(Contact contact) {
        if (findContact(contact.getName()) != null) {
            return false;
        }

        contacts.add(contact);
        return true;
    }

    public boolean updateContact(Contact oldContact, Contact newContact) {
        if (findContact(oldContact.getName()) == null) {
            return false;
        }

        if (!oldContact.getName().equals(newContact.getName()) && findContact(newContact.getName()) != null) {
            return false;
        }

        contacts.remove(oldContact);
        contacts.add(newContact);
        return true;
    }

    public boolean removeContact(Contact contact) {
        return contacts.remove(contact);
    }

    public Contact queryContact(String name) {
        return findContact(name);
    }

    public String queryContact(Contact contact) {
        Contact foundContact = findContact(contact.getName());
        return foundContact == null ? null : foundContact.getName();
    }

    public void printContacts() {
        System.out.println("Contact List");
        for (Contact contact : contacts) {
            System.out.println(contact.getName() + " -> " + contact.getPhoneNumber());
        }
    }

    private Contact findContact(String name) {
        for (Contact contact : contacts) {
            if (contact.getName().equalsIgnoreCase(name)) {
                return contact;
            }
        }
        return null;
    }
}
