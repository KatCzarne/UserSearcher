package com.katczarne;

import java.net.CookieStore;
import java.net.HttpCookie;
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
    //please for the love of god do not fucking save this with this field having anything in it
    private String cookie = "";
    private CookieStore cookies;

    public Users(String key){
        this.keyword = keyword +=key;
        constructedUri=uri+keyword+"&"+limit;
        try{
        con = HttpClient.newHttpClient();
        cookies.add(URI.create(uri), new HttpCookie(".ROBLOSECURITY", cookie));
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
            System.out.println("reqstring: "+ constructedUri + "\n");
            HttpResponse resp = con.send(req, HttpResponse.BodyHandlers.ofString());
            System.out.println(resp.statusCode());
            System.out.println(resp.body());
        }
        catch(Exception e)
        {System.out.println(e);}
    }

    public void updateCursor(String str){
        pageCursor = "cursor=" + str;
    }

}
