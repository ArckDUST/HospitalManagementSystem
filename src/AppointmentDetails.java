public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room){
        setDate(date);
        setTime(time);
        setRoom(room);
    }

    private void setDate(String date){
        if(date.trim().equals("")){
            this.date = "Null";
        }
        else {
            this.date = date;
        }
    }

    private void setTime(String time){
        if(time.trim().equals("")){
            this.time = "Null";
        }
        else {
            this.time = time;
        }
    }

    private void setRoom(String room){
        if(room.trim().equals("")){
            this.room = "Null";
        }
        else {
            this.room = room;
        }
    }

    public void displayInfo(){
        System.out.println("Date: " + date + ", Time: " + time + ", Room: " + room);
    }
}
