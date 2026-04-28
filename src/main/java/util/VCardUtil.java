package util;

import model.Contact;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class VCardUtil {
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");

    public static void exportToVCard(List<Contact> contacts, String filePath) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            for (Contact contact : contacts) {
                writer.println("BEGIN:VCARD");
                writer.println("VERSION:3.0");

                if (contact.getName() != null) {
                    writer.println("FN:" + contact.getName());
                    writer.println("N:" + contact.getName() + ";;;");
                }

                if (contact.getPhone() != null && !contact.getPhone().isEmpty()) {
                    writer.println("TEL;TYPE=HOME:" + contact.getPhone());
                }

                if (contact.getMobile() != null && !contact.getMobile().isEmpty()) {
                    writer.println("TEL;TYPE=CELL:" + contact.getMobile());
                }

                if (contact.getEmail() != null && !contact.getEmail().isEmpty()) {
                    writer.println("EMAIL:" + contact.getEmail());
                }

                if (contact.getPersonalWebsite() != null && !contact.getPersonalWebsite().isEmpty()) {
                    writer.println("URL:" + contact.getPersonalWebsite());
                }

                if (contact.getBirthday() != null) {
                    writer.println("BDAY:" + dateFormat.format(contact.getBirthday()));
                }

                if (contact.getCompany() != null && !contact.getCompany().isEmpty()) {
                    writer.println("ORG:" + contact.getCompany());
                }

                if (contact.getHomeAddress() != null && !contact.getHomeAddress().isEmpty()) {
                    writer.println("ADR;TYPE=HOME:;;" + contact.getHomeAddress() + ";;" +
                            (contact.getZipCode() != null ? contact.getZipCode() : "") + ";");
                }

                if (contact.getNotes() != null && !contact.getNotes().isEmpty()) {
                    writer.println("NOTE:" + contact.getNotes());
                }

                writer.println("END:VCARD");
            }
        }
    }

    public static List<Contact> importFromVCard(String filePath) throws IOException {
        List<Contact> contacts = new ArrayList<>();
        Contact currentContact = null;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();

                if (line.equals("BEGIN:VCARD")) {
                    currentContact = new Contact();
                } else if (line.equals("END:VCARD")) {
                    if (currentContact != null) {
                        contacts.add(currentContact);
                        currentContact = null;
                    }
                } else if (currentContact != null) {
                    String[] parts = line.split(":", 2);
                    if (parts.length == 2) {
                        String key = parts[0];
                        String value = parts[1];

                        switch (key) {
                            case "FN":
                            case "N":
                                currentContact.setName(value);
                                break;
                            case "TEL":
                                if (value != null) {
                                    if (currentContact.getMobile() == null) {
                                        currentContact.setMobile(value);
                                    } else if (currentContact.getPhone() == null) {
                                        currentContact.setPhone(value);
                                    }
                                }
                                break;
                            case "EMAIL":
                                currentContact.setEmail(value);
                                break;
                            case "URL":
                                currentContact.setPersonalWebsite(value);
                                break;
                            case "BDAY":
                                try {
                                    currentContact.setBirthday(dateFormat.parse(value));
                                } catch (Exception e) {
                                    // 忽略日期解析错误
                                }
                                break;
                            case "ORG":
                                currentContact.setCompany(value);
                                break;
                            case "ADR":
                                String[] adrParts = value.split(";");
                                if (adrParts.length >= 4) {
                                    currentContact.setHomeAddress(adrParts[3]);
                                }
                                break;
                            case "NOTE":
                                currentContact.setNotes(value);
                                break;
                        }
                    }
                }
            }
        }

        return contacts;
    }
}