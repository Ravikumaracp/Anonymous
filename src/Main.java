class A{
    void show(){
        System.out.println("Hi");
    }
}
//class B extends A{
//    void show(){
//        System.out.println("Hello");
//    }
//}
class main{
    public static void main(String[] args){
        A obj1=new A(){
            void show(){
                System.out.println("Hello");
            }
        };
        obj1.show();
    }
}