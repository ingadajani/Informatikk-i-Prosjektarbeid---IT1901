package main.java.com.gruppe25;

public class Bruker {
    String name;
    String password;
    Map<String, List<WorkoutSession>> brukerworkouts;

    public Bruker(String n, String p){
        this.name = n;
        this.passord = p;
    }
    public void addSession(WorkoutSession wsession){
        this.brukerworkouts[wsession.getName()] = wsession;
    }
    public void removeSession(WorkoutSession wsession){
        try{
            brukerworkouts.remove(wsession);
        }catch (NullPointerException e){

        }
    }

    //hvis man ønsker å endre på noen av øktene
    
    public WorkoutSession getSession(WorkoutSession wsession){
        try{
            return this.brukerworkouts.get(wsession);
        }catch (NullPointerException e){

        }
    }
}
