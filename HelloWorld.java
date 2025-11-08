public class HelloWorld {
    public static void main(String[] args) {
        Hi.sayHi(); // nama class dan funcionnya
        Greeting.sayGreet();
    }
}

class Hi {
    static void sayHi() {
        System.out.println("Hai Aku Alvin");
    }
}

class Greeting {
    static void sayGreet(){
        System.out.println("Mahasiswa Teknik Informatika");
    }
}
