package com.katczarne;

import java.net.CookieHandler;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.LinkedList;


public class Users {
    private LinkedList<User> users = new LinkedList<>();

    private String uri = "https://users.roblox.com/v1/users/search";
    private String constructedUri = "";
    private String keyword = "?keyword=";
    private String pageCursor = "cursor=";
    private String limit = "limit=50";

    private HttpClient con;
    private CookieHandler cookies;

    public Users(String keyword){
        this.keyword+=keyword;
        constructedUri=uri+keyword+"&"+limit;
        try{
        con = HttpClient.newHttpClient();
        cookies = CookieHandler.getDefault();
        }
        //i know i should catch each individual arg but im LAZY
        catch(Exception e){
            System.out.println(e);
        }
    }

    public void constructURI(){
        constructedUri=uri+keyword+"&"+pageCursor+"&"+limit;
    }

    public void request(){
        HttpRequest req = HttpRequest.newBuilder()
                          .uri(URI.create(constructedUri))
                          .GET()
                          .build();
        try{
        HttpResponse resp = con.send(req, HttpResponse.BodyHandlers.discarding());
        System.out.println(resp.body());
        }
        catch(Exception e)
        {System.out.println(e);}
    }

    public void updateCursor(String str){
        pageCursor = "cursor=" + str;
    }

}
