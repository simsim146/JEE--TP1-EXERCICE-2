public class Complexe {
     private float a;
     private float b;

     //setters and getters
    public void setB(float b) {
        this.b = b;
    }

    public void setA(float a) {
        this.a = a;
    }

    public float getA() {
        return a;
    }

    public float getB() {
        return b;
    }

    //constructeur par defaut:
    public Complexe(){
        a= 0;
        b=0;
    }
    //constructeur par parametres
    public Complexe(float a, float b){
        this.a = a;
        this.b =b;
    }
    //constructeur par copie
    public Complexe(Complexe z){
        a = z.a;
        b= z.b;
    }

    //methode afficher:
    public String afficher(){
        if (b>=0){
        return a+" +i"+b;
    }
            return a+" -i"+(-b);
    }

    //methode : le module d'un complexe:
    public float module(){
        return (float) Math.sqrt(a*a + b*b);
    }


    //methode : le conjugue d'un complexe
    public Complexe conjugue(){
        return new Complexe(a,-b);
    }

    //methode : la somme des nbres complexes
    public Complexe somme(Complexe z){
        float c = a + z.a;
        float d = b + z.b;
        return new Complexe(c,d);
    }

    //methode : multiplication des nbres complexes:
    public Complexe multiplication(Complexe z){
        float c = a*z.a - b*z.b;
        float d = a*z.b + b*z.a;
        return new Complexe(c,d);
    }

    //methode : l'argument d'un nbr complexe (en degree)
    public float argument(){
        double t = Math.atan2(b,a);
        return (float) Math.toDegrees(t) ;
    }


    //methode : notation exponentielle d'un complexe:
    public String affExp(){
        float module = this.module();
        float arg = this.argument();
        return module+"(cos("+arg+") + i*sin("+arg+"))" ;
    }




}

