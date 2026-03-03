public class ejer2 {
private String nombre;
private int nivel;
private int experiencia ;
private int vida ;
private boolean vivo;

public ejer2(String nombre){
    this.nombre = nombre;
    this.nivel = 1;
    this.experiencia = 0;
    this.vida = 100;
    this.vivo=true;

//ingresa nombre

}
public String getNombre(){
    return nombre;
}


//**********empieza a jugar ***************
public  void ganarexperiencia() {
    experiencia += 10;
    System.out.println(nombre + "el jugador gano 10 puntos de expericia ");

    if (experiencia >= 100) {
        subirnivel();

    }
}

//##### nivel
public void  subirnivel(){
    nivel++;
    experiencia =0;
    System.out.println(nombre+"****felicidades subiste de nivel***" + nivel);
}



//777777___77777   daño!!!!!
public void danorecibido(){
    if (!vivo){
        System.out.println(nombre+"##game mover##");
        return;
    }
    vida -= 20;
    if (vida <=0){
        vida=0;
        vivo=false;
        System.out.println((nombre+"estas muesrto ecxeso de daño "));
    }else{
        System.out.println(nombre+"recibio 15 de daño. vida actual:"+vida);
    }
}


//+++++++++ la cura para el daño +++++++


    public void curarse() {
        if (vivo) {
            System.out.println(nombre + " no puede curarse porque está muerto.");
            return;
        }

vida += 20;
        if (vida > 100) vida = 100;

        System.out.println(nombre + " se curó. Vida actual: " + vida);
}


// *****estado de salud 0_0 0_0**********



    // estado actual


public void mostrarEstado() {
    System.out.println("000000000___ESTADO ACTUAL___00000");
    System.out.println("nombre:" + nombre);
    System.out.println("nivel" + nivel);
    System.out.println("vida" + vida);
    System.out.println("experiencia" + experiencia);
    System.out.println("vivo?:" + (vivo ? "si" : "no"));
    System.out.println("0_0_0_0_0_0_0_0_0_0:3");



}
}
