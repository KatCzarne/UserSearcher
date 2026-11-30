package com.katczarne;
import java.util.Arrays;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * Individual User, created when mapping from a JSON file in {@link Page#Page(String, String, java.util.List) Page}
 * @author Katczarne
 * @see {@link Users#Users(com.fasterxml.jackson.databind.ObjectMapper) Users}
 * @see {@link Page#Page(String, String, java.util.List) Page}
 */
public class User {
  
    /**
     * All of these are given the final property because this isnt running on a server.
     * Every time this program is run its just going to re-init all of these values, and none of this is stored
     * There is no reason to need to change ts
     * 
     * The jackson notation just tells objectMapper what everything is supposed to map to :)
     */

    @JsonProperty("previousUsernames")
    private final String[] previousUsernames;
    @JsonProperty("hasVerifiedBadge")
    private final Boolean verified;
    @JsonProperty("id")
    private final String id;
    @JsonProperty("name")
    private final String name;
    @JsonProperty("displayName")
    private final String displayname;

    /**
     * Its a constructor, you know what constructors do
     * @param previousUsernames
     * @param id
     * @param name
     * @param displayName
     * @param verified
     */
    @JsonCreator 
    public User(@JsonProperty("previousUsernames") String[] previousUsernames,
                @JsonProperty("hasVerifiedBadge") Boolean verified, @JsonProperty("id") String id, 
                @JsonProperty("name") String name, @JsonProperty("displayName") String displayName){
        this.previousUsernames=previousUsernames;
        this.verified=verified;
        this.id=id;
        this.name=name;
        this.displayname=displayName;
    }

    public String getId(){
        return id;
    }
    public String getDisplayName(){
        return displayname;
    }
    public String getName(){
        return name;
    }
    public String[] getPreviousUsernames(){
        return previousUsernames;
    }
    public boolean getIsVerified(){
        return verified;
    }

    public boolean compareDisplayName(String str){
        if(str.equals(this.displayname)){return true;}
        return false;
    }

    @Override 
    public boolean equals(Object object){
        if(object instanceof User && ((User)object).getId().equals(this.id)){
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return ("id " + id + "\n" + 
                "display name " + displayname +"\n" + 
                "name " + name + "\n" +
                "previous " + Arrays.toString(previousUsernames) + "\n");
    }

}
