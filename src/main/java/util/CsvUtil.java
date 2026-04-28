package util;

import model.Contact;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class CsvUtil {
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    public static void exportToCsv(List<Contact> contacts, String filepath)throws IOException {
        try(PrintWriter writer = new PrintWriter(new FileWriter(filepath))) {
            writer.println("姓名,电话,手机,即时通信工具,即时通信账号,电子邮箱,个人主页,生日,工作单位,家庭地址,邮编,备注");

            for (Contact contact : contacts) {
                writer.println(String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s",
                        escapeCsv(contact.getName()),
                        escapeCsv(contact.getPhone()),
                        escapeCsv(contact.getMobile()),
                        escapeCsv(contact.getImTool()),
                        escapeCsv(contact.getImAccount()),
                        escapeCsv(contact.getEmail()),
                        escapeCsv(contact.getPersonalWebsite()),
                        contact.getBirthday() != null ? dateFormat.format(contact.getBirthday()) : "",
                        escapeCsv(contact.getCompany()),
                        escapeCsv(contact.getHomeAddress()),
                        escapeCsv(contact.getZipCode()),
                        escapeCsv(contact.getNotes())
                ));
            }

        }
    }

    public static List<Contact> importFromCsv(String filePath) throws IOException {
        List<Contact> contacts = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line = reader.readLine();


            while ((line = reader.readLine()) != null) {
                String[] fields = parseCsvLine(line);
                if (fields.length >= 12) {
                    Contact contact = new Contact();
                    contact.setName(fields[0]);
                    contact.setPhone(fields[1]);
                    contact.setMobile(fields[2]);
                    contact.setImTool(fields[3]);
                    contact.setImAccount(fields[4]);
                    contact.setEmail(fields[5]);
                    contact.setPersonalWebsite(fields[6]);


                    if (!fields[7].isEmpty()) {
                        contact.setBirthday(dateFormat.parse(fields[7]));
                    }

                    contact.setCompany(fields[8]);
                    contact.setHomeAddress(fields[9]);
                    contact.setZipCode(fields[10]);
                    contact.setNotes(fields[11]);

                    contacts.add(contact);
                }
            }
        } catch (Exception e) {
            throw new IOException("CSV导入失败: " + e.getMessage());
        }
        return contacts;
    }

    private static String escapeCsv(String value) {
        if (value == null) return "";
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            value = value.replace("\"", "\"\"");
            return "\"" + value + "\"";
        }
        return value;
    }

    private static String[] parseCsvLine(String line) {
        List<String> result = new ArrayList<>();
        boolean inQuotes = false;
        StringBuilder field = new StringBuilder();

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    field.append('"');
                    i++;
                } else {
                    inQuotes = !inQuotes;
                }
            } else if (c == ',' && !inQuotes) {
                result.add(field.toString());
                field = new StringBuilder();
            } else {
                field.append(c);
            }
        }
        result.add(field.toString());
        return result.toArray(new String[0]);
    }

}
