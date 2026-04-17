package model;

import java.io.Serializable;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;


public class Contact implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String name;
    private String phone;
    private String mobile;
    private String email;
    private String homeAddress;
    private String imTool;
    private String imAccount;
    private String personalWebsite;
    private Date birthday;
    private String photo;
    private String company;
    private String zipCode;
    private Set<String> groupIds;
    private String notes;

    public Contact() {
        this.id = UUID.randomUUID().toString();
        this.groupIds = new HashSet<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getHomeAddress() {
        return homeAddress;
    }

    public void setHomeAddress(String homeAddress) {
        this.homeAddress = homeAddress;
    }

    public String getImTool() {
        return imTool;
    }

    public void setImTool(String imTool) {
        this.imTool = imTool;
    }

    public String getImAccount() {
        return imAccount;
    }

    public void setImAccount(String imAccount) {
        this.imAccount = imAccount;
    }

    public String getPersonalWebsite() {
        return personalWebsite;
    }

    public void setPersonalWebsite(String personalWebsite) {
        this.personalWebsite = personalWebsite;
    }

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public Set<String> getGroupIds() {
        return groupIds;
    }

    public void setGroupIds(Set<String> groupIds) {
        this.groupIds = groupIds;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public void addGroupId(String groupId) {
        if(this.groupIds == null) {
            this.groupIds = new HashSet<>();
        }
        this.groupIds.add(groupId);
    }

    public void removeGroupId(String groupId) {
        if(this.groupIds != null) {
            this.groupIds.remove(groupId);
        }
    }

    public boolean isInGroupId(String groupId) {
        if(this.groupIds != null) {
            return this.groupIds.contains(groupId);
        }
        return false;
    }

    public String getPinyFirstLetter(){
        if(name == null || name.trim().isEmpty()){
            return "#";
        }
        char firstChar = name.charAt(0);
        if((firstChar >= 'A' && firstChar <= 'Z') || (firstChar >= 'a' && firstChar <= 'z')) {
            return String.valueOf(firstChar).toUpperCase();
        }
        return getChinesePinyinFirstLetter(firstChar);
    }

    public String getChinesePinyinFirstLetter(char ch){
        if(ch >= '\u4e00' && ch <= '\u9fa5') {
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
        return "#";
    }
}
