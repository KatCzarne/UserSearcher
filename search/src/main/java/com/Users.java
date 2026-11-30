package com;

import java.net.URI;
import java.net.URL;
import java.util.LinkedList;
import java.net.MalformedURLException;

public class Users {
    private LinkedList<User> users = new LinkedList<>();
    private String uri = "https://users.roblox.com/v1/users/search";
    private URL url;
    private String keyword = "?keyword=";
    private String pagecursor = "cursor=";

    public Users(String keyword){
        this.keyword=keyword;
        try{
        url = new URI(uri).toURL();
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
