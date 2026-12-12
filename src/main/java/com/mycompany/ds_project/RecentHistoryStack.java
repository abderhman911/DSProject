package DSProject. src.main. java. com. mycompany .ds_project;

public class RecentHistoryStack {

    
    
public static final int CAPACITY=10;    
private int [] stack;
private int top;

 
 
 public RecentHistoryStack()  {
   stack=new int [CAPACITY]  ;
       top = -1;
    }

 
 
public boolean Empty(){
   return  top == -1 ;
 
}

public boolean Full(){ 
  return top == CAPACITY -1 ;  
}
    

public void Push(int value){
  if (Full()){
    System.out.println("Is Full");
}
  else{
 top = top+1;
 stack[top]=value;
}
}
    
    

public int pop(){
if (Empty()){
    System.out.println("Is Empty");
    return '\0';
}
   else{
      int value = stack[top];  
     top = top-1;
     return value;}  
}


 public void clear() {
 top = -1 ; 
 }
 
 public int size(){
 return top+1;
 
 }
 
 
  public void display(){
    if (Empty()){
   System.out.println("stack s empty"); 
   return;
    }
  for (int i = top ; i>=0 ; i--){
      System.out.println(stack[i]); }
  }
 


}