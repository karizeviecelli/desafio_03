package com.crud.client.dto;

import java.time.Instant;

public class CustomError {
   private final Instant timestamp;
   private final Integer status;
   private final String error;

   private final String path;




    public CustomError(Instant timestamp,  Integer status,  String error, String path) {
        this.error = error;
       
        this.path = path;
        this.status = status;
        this.timestamp = timestamp;
    }




    public Instant getTimestamp() {
        return timestamp;
    }




    public Integer getStatus() {
        return status;
    }




    public String getError() {
        return error;
    }








    public String getPath() {
        return path;
    }


}




   

