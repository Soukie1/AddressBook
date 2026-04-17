package dao;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import model.*;

import java.io.*;
import java.lang.reflect.Type;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class GroupDAO {
    private static final String DATA_FILE = "data/contacts.json";
    private Map<String, Group> groups;
    private Gson gson;

    public GroupDAO() {
        this.groups = new ConcurrentHashMap<>();
        this.gson = new GsonBuilder().setPrettyPrinting().create();
        loadData();
        initDefaultGroup();
    }


    private void loadData() {//文件加载分组数据
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return;
        }

        try(Reader reader = new FileReader(file)){
            Type type = new TypeToken<Map<String, Group>>() {}.getType();
            Map<String, Group> loaded = gson.fromJson(reader, type);

            if(loaded != null){
                groups.putAll(loaded);
            }
        }catch (Exception e){
            e.printStackTrace();
        }

    }

    private void initDefaultGroup() {
        if(!groups.containsKey("all")){
            Group allgroup = new Group("所有联系人");
            allgroup.setId("all");
            groups.put("all",allgroup);
            saveData();
        }
        
    }

    private void saveData() {
        File file = new File(DATA_FILE);
        file.getParentFile().mkdirs();

        try (Writer writer = new FileWriter(file)){
            gson.toJson(groups, writer);
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public boolean addGroup(Group group){
        if(group == null || group.getId() == null || !groups.containsKey(group.getId())){
            return false;
        }
        groups.put(group.getId(), group);
        saveData();
        return true;
    }

    public boolean updateGroup(Group group){
        if(group == null || !groups.containsKey(group.getId()) ){
            return false;
        }
        groups.put(group.getId(), group);
        saveData();
        return true;
    }

    public boolean deleteGroup(String id){
        if(id == null || !groups.containsKey(id) || "all".equals(id)){
            return false;
        }
        groups.remove(id);
        saveData();
        return true;
    }

    public Group getGroup(String id){
        return groups.get(id);
    }

    public Group getGroupByName(String name){
        for(Group group : groups.values()){
            if(group.getName().equals(name)){
                return group;
            }
        }
        return null;
    }

    public List<Group> getAllGroup(){//获取所有分组
        List<Group> groupList = new ArrayList<>(groups.values());
        groupList.sort((g1,g2) ->{
            if("all".equals(g1.getId())) return -1;
            if("all".equals(g2.getId())) return 1;
            return g1.getName().compareTo(g2.getName());
        });
        return groupList;
    }

}
