public class Robot{
    String nombre;
    Integer energia;
    Integer reparaciones;
    Integer ataque;

    Robot(String nombre, Integer energia, Integer ataque){
        this.nombre = nombre;
        this.energia = energia;
        this.ataque = ataque;
        this.reparaciones = 2;
    }

 void atacar (Robot otro){
    otro.energia = otro.energia - ataque;
    System.out.println(nombre + "Ataco a" + otro.nombre + "le causo " + ataque + " de daño y lo dejo con " + otro.energia +  " de energia ");

} 
void reparar(){
    if(reparaciones > 0){
        energia = energia + 20;
        reparaciones = reparaciones -1;
        System.out.println(nombre + "se reparo: +20 de energia y ahora tiene" + energia + "le quedan" + reparaciones + "reparaciones");
    } else{
        System.out.println(nombre + "ya no tiene repaciones disponibles");
    } 
}  
void mostrarEstado(){
    System.out.println(nombre + " | Energia: " + energia + " | Ataque: " + ataque + " | Reparaciones:" + reparaciones);
   
}
}
    
