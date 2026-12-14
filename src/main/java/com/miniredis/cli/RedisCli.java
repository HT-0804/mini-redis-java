package com.miniredis.cli;

import com.miniredis.core.MiniRedisEngine;

import java.util.Scanner;
import java.util.Set;

public class RedisCli {
    private final MiniRedisEngine engine;

    public RedisCli(MiniRedisEngine engine) {
        this.engine = engine;
    }
    public void start(){
            Scanner scanner = new Scanner(System.in);
            System.out.println("MiniRedis v1.0.0 - Type HELP  for commands or EXIT to quit. ");
            while(true){
                System.out.print("miniredis> ");
                String input = scanner.nextLine().trim();
                if(input.equalsIgnoreCase("EXIT")){
                    break;
                }else if(input.isEmpty()){
                    continue;
                }
                String[] parts = input.split("\\s+",3);
                try{
                    switch(parts[0].toUpperCase()){
                        case "SET" ->{
                           if(parts.length != 3) {
                               System.out.println("Usage: SET <key> <value>");
                               break;
                           }
                           engine.set(parts[1], parts[2]);
                            System.out.println("OK");
                        }
                        case "GET" ->{
                            if(parts.length != 2) {
                                System.out.println("Usage: GET <key>");
                                break;
                            }
                            String value = engine.get(parts[1]);
                            System.out.println(value == null ?"(nil)" : value);
                        }
                        case "DEL" ->{
                            if(parts.length != 2) {
                                System.out.println("Usage: DEL <key>");
                                break;
                            }
                            System.out.println(engine.delete(parts[1]) ? 1:0);
                        }
                        case "EXISTS" ->{
                            if(parts.length != 2) {
                                System.out.println("Usage: EXISTS <key>");
                                break;
                            }
                            System.out.println(engine.exists(parts[1]) ? 1:0);
                        }
                        case "KEYS" ->{
                            Set<String> keys = engine.keys();
                            System.out.println(keys.isEmpty()? "(nil)":String.join(",", keys));
                        }
                        case "HELP" ->{
                            System.out.println("Commands: SET <key> <value> | GET <key> | DEL <key> | EXISTS <key> | KEYS | EXIT");
                        }
                        default ->{
                            System.out.println("Unknown Command. Type HELP for available commands");
                        }
                    }
                }catch(Exception e){
                    System.out.println(e.getMessage());
                }

            }
        scanner.close();
        System.out.println("Shutting down MiniRedis......");
        }

    }

