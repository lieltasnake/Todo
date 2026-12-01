package com.mycompany.doproject;

public class Task {

    private int id;
    private String title;
    private String location;
    private String task_date;
    private String notes;
    private String hour;
    private String minut;
    private String ampm;

    public Task(int id, String title, String location, String task_date,
                String notes, String hour, String minut, String ampm) {
        this.id = id;
        this.title = title;
        this.location = location;
        this.task_date = task_date;
        this.notes = notes;
        this.hour = hour;
        this.minut = minut;
        this.ampm = ampm;
   
        }

    
    public int getId() {
        return id;
          }
            public String getTitle() {
            return title;
           }
                 public String getLocation() {
                       return location; 
      }
                        public String getTask_date() { 
                               return task_date; 
        }
                         public String getNotes() { 
                                       return notes; 
            }
                                          public String getHour() {
                                                   return hour; 
    }
                                                 public String getMinut() {
                                                        return minut;
    }
                                    public String getAmPm() { 
                                            return ampm; 
    }

    public void setTitle(String title) {
            this.title = title;
    }
                 public void setLocation(String location) { 
                         this.location = location;
    }
                      public void setTask_date(String task_date) {
                       this.task_date = task_date; 
    }
                           public void setNotes(String notes) {
                                this.notes = notes; 
    }
                                    public void setHour(String hour) { 
                       this.hour = hour;
    }
           public void setMinut(String minut) {
             this.minut = minut; 
    }
           public void setAmPm(String ampm) { 
                 this.ampm = ampm;
    }

            public String getFullTime() {
                return hour + ":" + minut + " " + ampm;
    }

      @Override
    public String toString() {
        return title + " | " + location + " | " + task_date + " | " + getFullTime();
    }
}