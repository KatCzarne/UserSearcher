package com.katczarne;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * Represents a single page, 
 * @author Katczarne
 * @see {@link Page#Page(String, String, java.util.List) Page}
 * 
 */
public class Page {
    
    @JsonProperty("previousPageCursor")
    private String previous;
    @JsonProperty("nextPageCursor")
    private String next;
    @JsonProperty("data")
    private List<User> data;

    @JsonCreator 
    public Page(@JsonProperty("previousPageCursor") String pre,
                @JsonProperty("nextPageCursor") String nex,
                @JsonProperty("data") List<User> dat){
        this.previous=pre;
        this.next=nex;
        this.data=dat;
    }

    public String getPrevious(){return this.previous;}
    public String getNext(){return this.next;}
    public List<User> getData(){return this.data;}


    public String toStringShort(){
        String returnString = "";
        for(User u : data){
            returnString += u.getId() + "\n";
        }
        return returnString;
    }
    @Override 
    public String toString(){
        return ("previous " + this.previous + "\n"+
                "next " + this.next + "\n" + 
                data + "\n"
        );
    }
}
