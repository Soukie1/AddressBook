package service;

import dao.ContactDAO;
import dao.GroupDAO;
import model.Contact;
import model.Group;

import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class ContactService {
    private ContactDAO contactDAO;
    private GroupDAO groupDAO;

    public ContactService() {
        this.contactDAO = new ContactDAO();
        this.groupDAO = new GroupDAO();
    }

    public boolean addContact(Contact contact) {
        return contactDAO.addContact(contact);
    }

    public boolean updateContact(Contact contact) {
        return contactDAO.updateContact(contact);
    }

    public boolean deleteContact(String id) {
        return contactDAO.deleteContact(id);
    }

    public Contact getContact(String id) {
        return contactDAO.getContact(id);
    }

    public List<Contact> getAllContacts() {
        List<Contact> contacts = contactDAO.getAllContacts();
        contacts.sort(Comparator.comparing(Contact::getName));
        return contacts;
    }

    public List<Contact> getContactsByGroup(String groupId) {
        if ("all".equals(groupId)) {
            return getAllContacts();
        }
        List<Contact> contacts = contactDAO.getContactsByGroup(groupId);
        contacts.sort(Comparator.comparing(Contact::getName));
        return contacts;
    }

    public Map<String, List<Contact>> getContactsGroupedByLetter(List<Contact> contacts) {
        Map<String, List<Contact>> grouped = new TreeMap<>();

        for (Contact contact : contacts) {
            String letter = contact.getPinyinFirstLetter();
            grouped.computeIfAbsent(letter, k -> new ArrayList<>()).add(contact);
        }

        return grouped;
    }

    public List<Contact> searchContacts(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllContacts();
        }

        String lowerKeyword = keyword.toLowerCase().trim();
        List<Contact> results = new ArrayList<>();

        for (Contact contact : contactDAO.getAllContacts()) {
            if (matchesKeyword(contact, lowerKeyword)) {
                results.add(contact);
            }
        }

        results.sort(Comparator.comparing(Contact::getName));
        return results;
    }

    private boolean matchesKeyword(Contact contact, String keyword) {
        // 姓名匹配
        if (contact.getName() != null && contact.getName().toLowerCase().contains(keyword)) {
            return true;
        }
        // 电话匹配
        if (contact.getPhone() != null && contact.getPhone().contains(keyword)) {
            return true;
        }
        // 手机匹配
        if (contact.getMobile() != null && contact.getMobile().contains(keyword)) {
            return true;
        }
        // 拼音首字母匹配（简化版）
        String pinyinFirst = getPinyinFirstLetters(contact.getName());
        if (pinyinFirst != null && pinyinFirst.toLowerCase().contains(keyword)) {
            return true;
        }
        // 全拼匹配（简化版）
        String fullPinyin = getFullPinyin(contact.getName());
        if (fullPinyin != null && fullPinyin.toLowerCase().contains(keyword)) {
            return true;
        }

        return false;
    }

    private String getPinyinFirstLetters(String name) {
        if (name == null || name.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        for (char c : name.toCharArray()) {
            if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z')) {
                sb.append(Character.toUpperCase(c));
            } else if (c >= '\u4e00' && c <= '\u9fa5') {
                // 简单的中文拼音首字母映射
                sb.append(getChineseFirstLetter(c));
            }
        }
        return sb.toString();
    }

    private String getChineseFirstLetter(char ch) {
        // 简化的拼音首字母映射，实际应用中应使用拼音库
        if (ch < '\u5b57') return "A";
        if (ch < '\u5c3c') return "B";
        if (ch < '\u5e38') return "C";
        if (ch < '\u5f20') return "D";
        if (ch < '\u60e0') return "E";
        if (ch < '\u67e5') return "F";
        if (ch < '\u6c5f') return "G";
        if (ch < '\u6d77') return "H";
        if (ch < '\u673a') return "J";
        if (ch < '\u6797') return "K";
        if (ch < '\u6d1b') return "L";
        if (ch < '\u6e2c') return "M";
        if (ch < '\u6e90') return "N";
        if (ch < '\u6f58') return "P";
        if (ch < '\u6e05') return "Q";
        if (ch < '\u6c88') return "R";
        if (ch < '\u6df1') return "S";
        if (ch < '\u5929') return "T";
        if (ch < '\u6587') return "W";
        if (ch < '\u5c0f') return "X";
        if (ch < '\u9898') return "Y";
        return "Z";
    }

    private String getFullPinyin(String name) {
        // 简化实现，返回拼音首字母
        return getPinyinFirstLetters(name);
    }

    public void addContactToGroup(String contactId, String groupId) {
        Contact contact = contactDAO.getContact(contactId);
        if (contact != null) {
            contact.addGroup(groupId);
            contactDAO.updateContact(contact);
        }
    }

    public void removeContactFromGroup(String contactId, String groupId) {
        Contact contact = contactDAO.getContact(contactId);
        if (contact != null) {
            contact.removeGroup(groupId);
            contactDAO.updateContact(contact);
        }
    }

    public void addContactsToGroup(List<String> contactIds, String groupId) {
        for (String contactId : contactIds) {
            addContactToGroup(contactId, groupId);
        }
    }

    public void removeContactsFromGroup(List<String> contactIds, String groupId) {
        for (String contactId : contactIds) {
            removeContactFromGroup(contactId, groupId);
        }
    }

    public void importContacts(List<Contact> contacts) {
        contactDAO.importContacts(contacts);
    }

    public List<Contact> exportAllContacts() {
        return getAllContacts();
    }
}