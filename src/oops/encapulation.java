package oops;

class Account {
    private String name="Garvit";
    private int bal=2000;
    int upipin=1234;

    int getter() {
        return bal;
    }

    void setter (int amt,int upiid) {
        if (upipin == upiid) {
            bal = bal + amt;
        } else {
            System.out.println("Unauthorized User");
        }
    }
    void display (){
        System.out.println(name+" "+bal);
    }
}





public class encapulation {
    public static void main (String[]arg){
        Account a=new Account();
        System.out.println("intial bal");
        System.out.println(a.getter());
        a.display();
        a.setter(3000,123);
        System.out.println("Balance after update");
        a.getter();
        a.display();

    }
}
