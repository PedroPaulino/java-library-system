package domain;

import java.util.UUID;

public class User {
    private UUID id;
    private String name;

    public User(String name){
        this.name = name;
        this.id = UUID.randomUUID();
    }

    public void setName(String newName){
        this.name = newName;
    }

    public String getName(){
        return this.name;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID newId) {
        this.id = newId;
    }  
}
