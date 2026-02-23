package api.payload;

public class Category {
    // "id": 0,
    //    "name": "string
    private int id;
    private String name;

    public Category(){}

    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id=id;
    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }


}
