import java.util.ArrayList;
class alph{
    private int id;
    private String name;
    public alph(int id, String name) {this.id = id;   this.name = name; }
    public int getId() {return id;}
    public void setId(int id) { this.id = id; }
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public alph() { }
}
public class try4 {
    public static void main(String[] args) {
        ArrayList <alph> s=new ArrayList<>();
        alph a=new alph();
        //////////////////////
        a.setId(a.getId()+1);
        alph a2=new alph(a.getId(),"bbbb");
        //////////////////////
        alph a3=new alph(a.getId(),"cccc");
        a.setId(a.getId()+1);
        //////////////////////
        alph a4=new alph(a.getId(),"dddd");
        a.setId(a.getId()+1);
        //////////////////////
        alph a5=new alph(a.getId(),"eeee");
        a.setId(a.getId()+1);
        //////////////////////
        alph a6=new alph(a.getId(),"ffff");
        a.setId(a.getId()+1);
        //////////////////////
        System.out.println(a2.getId()+"\n"+a3.getId()+"\n"+a4.getId()+"\n"+a5.getId()+"\n"+a6.getId()+"\n");
    }}
