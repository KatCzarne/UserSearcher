package com.katczarne;

import java.util.LinkedList;

/**
 *  Manager for whole class of users, loaded in from {@link Pages#initAllPages()}
 * @author Katczarne
 * @see {@link Page#Page(String, String, java.util.List) Page}
 * 
*/
public class Users {
    private LinkedList<User> users;

    public Users(){
        this.users = new LinkedList<>();
    }

    public void addUser(User user){users.add(user);}
    public LinkedList<User> getUsers(){return this.users;}

    
    public boolean compare(Object obj, Object obj2){
        if(obj instanceof User && obj2 instanceof User){
            return ((User)obj).equals((User)obj2);
        }
        return false;
    }

    public LinkedList<User> compAllUsersDisplays(String s){
        LinkedList<User> l = new LinkedList<>();
        for(User u : users){
            if(s.equals(u.getDisplayName())){l.add(u);}
        }
        return l;
    }
    public LinkedList<User> compAllNames(String s){
        LinkedList<User> l = new LinkedList<>();
        for(User u : users){
            if(s.equals(u.getName())){l.add(u);}
        }
        return l;
    }

    @Override 
    public String toString(){
        return users.toString();
    }
   
}
