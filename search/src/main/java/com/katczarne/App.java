package com.katczarne;

import com.fasterxml.jackson.databind.ObjectMapper;

public class App 
{
    public static void main( String[] args )
    {
        //PLEASE DO NOT SAVE THIS FOR THE LOVE OF GOD
        String cookie= "";
        
        ObjectMapper map = new ObjectMapper();
        Pages p = new Pages("kbur",cookie, map);
        p.initPages(3);
        Users u = p.initUsers();
        System.out.println(u.compAllUsersDisplays("kylethatboyburm1"));
    }
}
