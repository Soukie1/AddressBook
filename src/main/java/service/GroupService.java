package service;

import dao.GroupDAO;
import model.Group;

import java.util.List;

public class GroupService {
    private GroupDAO groupDAO =  new GroupDAO();

    public GroupService(GroupDAO groupDAO) {
        this.groupDAO = groupDAO;
    }

    public GroupService() {
    }

    public boolean addGroup(Group group) {
        if(groupDAO.getGroupByName(group.getName()) != null) {
            return false;
        }
        return groupDAO.addGroup(group);
    }

    public boolean addGroup(String name){
        Group group = new Group(name);
        return addGroup(group);
    }

    public boolean deleteGroup(String id){
        return groupDAO.deleteGroup(id);
    }

    public Group getGroup(String id){
        return groupDAO.getGroup(id);
    }

    public List<Group> getAllGroup(){
        return groupDAO.getAllGroup();
    }

    public boolean updateGroup(Group group) {
        return groupDAO.updateGroup(group);
    }
}
