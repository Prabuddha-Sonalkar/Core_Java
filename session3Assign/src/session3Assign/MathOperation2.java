package session3Assign;

class MathOperation2{
 void multiply(int a,int b){
  System.out.println("Multiplication of 2 integers = "+(a*b));
 }
 void multiply(float a,float b,float c){
  System.out.println("Multiplication of 3 floats = "+(a*b*c));
 }
 void multiply(int arr[]){
  int prod=1;
  for(int i=0;i<arr.length;i++){
   prod=prod*arr[i];
  }
  System.out.println("Multiplication of array elements = "+prod);
 }
 void multiply(double a,int b){
  System.out.println("Multiplication of double and int = "+(a*b));
 }
 public static void main(String args[]){
MathOperation2 m=new MathOperation2();
 m.multiply(2,3);
 m.multiply(2.5f,3.0f,4.0f);
 int arr[]={1,2,3,4};
 m.multiply(arr);
 m.multiply(2.5,4);
 }
}
