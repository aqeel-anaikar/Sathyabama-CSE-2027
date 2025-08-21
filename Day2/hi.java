// 

class AQEEL{
    void SUPER(){
        System.out.println("My Class");
    }
}
class Math extends AQEEL{
    void formula(){
        System.out.println("(A+B)^2 = A^2 +2AB + B^2");
    }
}
class Chemistry extends AQEEL{
    void chemicalformula(){
        System.out.println("O3");
    }
}
class Biology extends AQEEL{
    void boi(){
        System.out.println("YO Bro Im Bio");
    }
}
public class hi {
    public static void main(String[] args) {
        Biology b = new Biology();
        Chemistry c = new Chemistry();
        Math m = new Math();
        
        b.SUPER();
        c.SUPER();
        m.SUPER();
    }
}
