package com.katczarne;

import java.net.CookieManager;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.LinkedList;

import com.fasterxml.jackson.databind.ObjectMapper;
/**
 *  Individual Page, initialized by {@link Pages#createPage() Pages.createPage()}
 * @author Katczarne
 */
public class Pages {
    //base uri for searching, if i ever feel not lazy maybe ill allow this to be changed/initialized if i turn this into an actual tool for everyone.
    private String uri = "https://users.roblox.com/v1/users/search";
    private String constructedUri = "";
    private String keyword = "?keyword=";
    private String pageCursor = "cursor=";
    private String limit = "limit=10";

    private HttpClient con;
    private String cookie;
    private CookieStore cookies;
    
    private String responseBody;
    private int responseCode;

    private ObjectMapper mapper;
    private LinkedList<Page> pages = new LinkedList<>();

    public Pages(String key, String cook, ObjectMapper map){
        this.keyword = keyword +=key;
        this.cookie = cook;
        this.mapper = map;

        constructedUri=uri+keyword+"&"+limit;
        try{
            this.con = HttpClient.newHttpClient();
            cookies = new CookieManager().getCookieStore();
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

    /**
     * Uses {@link HttpClient#send(HttpRequest, BodyHandler<T>) HttpClient.send()} to retrieve data from the ROBLOX json api.
     * 
     * Data is then fed to the responsebody for it to be parsed by {@link #createPage() Pages.createPage()}
     */
    @SuppressWarnings("unused")
    public void request(){
        HttpRequest req = HttpRequest.newBuilder()
                          .uri(URI.create(constructedUri))
                          .GET()
                          .build();
        try{
            
            HttpResponse<String> resp = con.send(req, HttpResponse.BodyHandlers.ofString());
            responseBody = resp.body();
            responseCode = resp.statusCode();
            //little more debug code :)
            if(false){
                System.out.println("reqstring: "+ constructedUri + "\n");
                System.out.println(responseCode);
                System.out.println(responseBody);
            }
        }
        catch(Exception e)
        {System.out.println(e);}
    }
    /**
    *Takes a input string and formats it for the pagecursor field. 
    *
    * @param str input string for a nextpage/previouspage cursor
    */
     public void updateCursor(String str){pageCursor = "cursor=" + str;}

     /**
      * Makes a call to {@link #request() Pages.request()} to initialize page data and writes it into an instance of {@link Page#Page(String, String, List<User>) Page}
      */
    public void createPage(){
        try{
            while(true){
                request();
                if(responseCode!=200){
                    System.out.println("\nWAITING 1 MINUTE\n");
                    //I KNOW THIS IS BAD PRACTICE ITS FINE
                    Thread.sleep(60000);}

                if(responseCode==200){
                    Page p = mapper.readValue(responseBody, Page.class);
                    pages.add(p);

                    //a little bit of debug code
                    if(false){System.out.println(p.toStringShort());}
                    break;
                }
                
            }
        }
        catch(Exception e){
            System.out.println(e);
        }
    }

    /**
     * abuses the properties of {@link Page#getNext()} to iterate through all pages in the data
     * 
     * adds all pages into pages
     */
    public void initAllPages(){
        if(pages.isEmpty()){createPage();}
        while(true){
            // System.out.println("Before: " + pageCursor);
            updateCursor(pages.getLast().getNext());
            constructURI();
            // System.out.println("After " + pageCursor);
            createPage();
            if(pages.getLast().getNext() == null){break;}
        }
        System.out.println("\n\n DONE");
    }

    public void initPages(int num){
        if(pages.isEmpty()){createPage();num--;}
        if(num < 0){System.out.println("NUM MUST BE GREATER THAN 0"); return;}
        for(int i=0; i<num;i++){
            updateCursor(pages.getLast().getNext());
            constructURI();
            createPage();
        }
    }

    public Users initUsers(){
        Users u = new Users();
        for(Page p : pages){
            for(User us : p.getData()){
                u.addUser(us);
            }
        }
        return u;
    }
}
