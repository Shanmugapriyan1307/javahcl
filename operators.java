class operators {
    public void Arithmetic() {
        int a = 10, b = 5;
        System.out.println(a + b); 
        System.out.println(a - b);
        System.out.println(a * b); 
        System.out.println(a / b); 
        System.out.println(a % b);
    }
        public void relational(){
        int a = 10, b = 5;
        System.out.println(a > b); 
        System.out.println(a < b);  
        System.out.println(a == b); 
    }
     public void logical(){
        int a = 10;
        System.out.println(a > 5 && a < 20); 
        System.out.println(a > 5 || a > 20); 
        System.out.println(!(a > 5));        
    }

    public void Assignment(){
        int a = 10;
        a += 5;  // a = a + 5
        System.out.println(a); // 15
    }
}
  