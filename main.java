class student{
  
   String name;
   int age;
void setdata(String name,int age){
this.name=name;
this.age=age;

}
}
class main{
public static void main(String []args){

  student s1 = new student();
s1.setdata("priti",20);

System.out.println(s1.name);
System.out.println(s1.age);
}
}
