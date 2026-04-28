package dao;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import model.*;

import java.io.*;
import java.lang.reflect.Type;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ContactDAO {
    private static final String DATE_FILE = "data/contacts.json";
    private Map<String, Contact> contacts;
    private Gson gson;

    public ContactDAO() {
        this.gson = new GsonBuilder().setDateFormat("yyyy-MM-dd HH:mm:ss").setPrettyPrinting().create();
        this.contacts = new ConcurrentHashMap<>();
        loadData();
    }

    private void loadData(){
        File file = new File(DATE_FILE);
        if(!file.exists()){
            return;
        }

        try(Reader reader = new FileReader(file)){
            Type type = new TypeToken<Map<String, Contact>>(){}.getType();

            Map<String, Contact> loaded = gson.fromJson(reader,type);
            if(loaded != null){
                contacts.putAll(loaded);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void saveData(){
        File file = new File(DATE_FILE);
        file.getParentFile().mkdirs();

        try(Writer writer = new FileWriter(file)){
            gson.toJson(contacts, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean addContact(Contact contact){
        if(contact == null || contact.getId() == null){
            return false;
        }
        //存入内存
        contacts.put(contact.getId(), contact);
        saveData();
        return true;
    }

    public boolean updateContact(Contact contact){
        if(contact == null || !contacts.containsKey(contact.getId())){
            return false;
        }
        contacts.put(contact.getId(), contact);
        saveData();
        return true;
    }

    public boolean deleteContact(String id){
        if(id == null || !contacts.containsKey(id)){
            return false;
        }
        contacts.remove(id);
        saveData();
        return true;
    }

    public Contact getContact(String id){
        return contacts.get(id);
    }

    public List<Contact> getAllContacts(){
        return new ArrayList<>(contacts.values());
    }

    public List<Contact> getContactsByGroup(String groupId){
        List <Contact> result = new ArrayList<>();
        for(Contact contact : contacts.values()){
            if(contact.isInGroup(groupId)){
                result.add(contact);
            }
        }
        return result;
    }

    public void clear(){
        contacts.clear();
        saveData();
    }

    public void importContacts(List<Contact> contactList){
        for(Contact contact : contactList){
            if(contact.getId() == null){
                contact.setId(UUID.randomUUID().toString());
            }
        }
        saveData();
    }
}
