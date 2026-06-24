package Clases;

public class Tela {
    
     //Nombre del producto
         private String nombre;
    
     //Precio del producto
         private float precio;
    
     //Descripción del producto
         private String descripcion;
    
     //Unidades a disposicion
         private float stock = 0;
          
     //Si la tela es fraccionable o no
         private boolean isFraccionable;
 

    public Tela(String nombre, float precio, String descripcion, boolean isFraccionable) {
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
        this.isFraccionable = isFraccionable;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public float getPrecio() {
        return precio;
    }

    public void setPrecio(float precio) {
        this.precio = precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setStock(float stock) {
        this.stock = stock;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void aumentarStock(float cantidad) {
        stock = stock + cantidad;
    }



    public void disminuirStock(float cantidad) {
        if (cantidad <= 0) {
             return; 
        }
   
        if (this.isFraccionable) {
            this.stock = this.stock - cantidad;
        } 

        else {
            if (cantidad == (int) cantidad) {
                this.stock = this.stock - cantidad;
            }   
            else {
                System.out.println("Error: No se puede comprar una cantidad fraccionada de esta tela.");
            }            
        }
    }
   

    public float getStock() {
        return stock;
    }
    
}
