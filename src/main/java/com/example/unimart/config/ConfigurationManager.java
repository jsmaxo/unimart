package com.example.unimart.config;

public class ConfigurationManager {

    private static ConfigurationManager instance;

    private ConfigurationManager(){

    }

    public static synchronized ConfigurationManager getInstance(){

        if(instance == null){

            instance = new ConfigurationManager();

        }

        return instance;

    }

    public String getApiKey(){

        return "sk_test_123";

    }

}