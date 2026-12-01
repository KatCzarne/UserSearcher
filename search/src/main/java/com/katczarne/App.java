package com.katczarne;

import java.io.Console;

import com.fasterxml.jackson.databind.ObjectMapper;

public class App 
{
    private ObjectMapper mapper;
    private Console con;
    private Pages p;
    private Users u;
    public App(){
        this.mapper = new ObjectMapper();
        this.con = System.console();
    }
    public void options(){
        System.out.println("Welcome to the command line tool for the ROBLOX User Comparison Tool (RUCT)\n Options are: q (quit), init (initialize), initUsers (initialize Users), compDisp (compare display names), help\n");
        while(true){
            String inp = con.readLine();
            switch (inp) {
                case "q" :
                    return;
                case "init" : 
                    String key = con.readLine("Input the name (or partial name) you want to be used: ");
                    System.out.println("\n");
                    String cookie = con.readLine("Please paste your ROBLOSECURITY cookie: ");
                    p = new Pages(key, cookie, mapper);
                    System.out.println("initialization done!\n");
                    break;
                case "initUsers":
                    String num = con.readLine("Please input the number of pages you want to read (all for all): ");
                    if(num.equals("all")){
                        inp = con.readLine("\nAre you SURE you want to read all pages? This may result in incredibly long waiting times (y/n).");
                        if(inp.equals("y")){
                            p.initAllPages();
                            u = p.initUsers();
                            System.out.println("user initialization done!");
                        }
                        break;
                    }
                    p.initPages(Integer.parseInt(num));
                    u = p.initUsers();
                    System.out.println("user initialization done!");
                    break;
                case "compDisp":
                    inp = con.readLine("What is the exact user displayname youre looking for? ");
                    System.out.println(u.compAllUsersDisplays(inp));
                case "help":
                    System.out.println("Options are: q (quit), init (initialize), initUsers (initialize Users), compDisp (compare display names), help\n");
                    break;
                default:
                    System.out.println("Thats not a recognized command!\n");
            }
        }
    }

    public static void main( String[] args )
    {
        App a = new App();
        a.options();
    }
}
