package digital-library-system.LibraryD;

public interface EBook {
    void display();
    String getTittle();
}
class RealEBook implements EBook{
String dataFile;
RealEBook(String dataFile){
    this.dataFile=dataFile;
    loadBook( dataFile);
}
@Override
public void display(){

System.out.println("displaying file" +dataFile);
}
public void loadBook(){
    System.out.println("Loading from inside" +dataFile);
}
}
class Proxy implements EBook{
    protected RealEBook realeBook;
    String dataFile;
   
    Proxy(String dataFile){
this.dataFile=dataFile;

}
    @Override
    public void display(){
if(realeBook ==null){
realeBook=new RealEBook(dataFile);
realeBook.loadBook();
    }
    realeBook.display();
}
}

