public class TipeData {
    public static void main(String[] args){
        /*
        TIPE DATA 
          
        Angka
            Integer        -> int       -> bilangan bulat
            long           -> long      -> melebihi int
            long long      -> long long -> melebihi long
            floating point -> float     -> bilangan berkoma
            double         -> double    -> bilangan berkoma yang digitnya banyak    
            
        Text
            string (kalimat)
            char   (karakter) 

        Boolean
            bool -> true/false
         */
        int umur = 12;
        float tinggi = (float) 170.9;
        double berat = 60.9;
        String aku = "alvin";
        boolean sehat = true;
        System.out.println(aku);
        System.out.println("umur saya adalah " + umur);
        System.out.println(tinggi);
        System.out.print(berat);
        System.out.print("\n" + sehat);
    }
}
