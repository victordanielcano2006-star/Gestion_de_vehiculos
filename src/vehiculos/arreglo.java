/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculos;

/**
 *
 * @author Victor Daniel
 */
public class arreglo {
 int CantVehiculos;
 String ArrPlaca[];
 String ArrPropietario[];
 String ArrMarca[];
 String ArrModelo[];
 String ArrFVSOAT[];
 String ArrFVTecnomecanica[];
 
 public arreglo(int c){
 CantVehiculos = c;
 ArrPlaca = new String [c];
 ArrPropietario = new String [c];
 ArrMarca = new String [c];
 ArrModelo = new String [c];
 ArrFVSOAT = new String [c];
 ArrFVTecnomecanica = new String [c];
}

void LlevaPlaca(String Placa, int pos)
 {  ArrPlaca[pos]= Placa;  }
 void LlevaPropietario(String Propietario, int pos)
 { ArrPropietario[pos]= Propietario;  }
 void LlevaMarca(String Marca, int pos)
 { ArrMarca[pos]= Marca;  }
 void LlevaModelo(String Modelo, int pos)
 { ArrModelo[pos]= Modelo;  }
 void LlevaFVSOAT(String FVSOAT, int pos)
 { ArrFVSOAT[pos]= FVSOAT; }
 void LlevaFVTecnomecanica(String FVTecnomecanica, int pos)
 { ArrFVTecnomecanica[pos]= FVTecnomecanica; }
 
int TraeCantVehiculos()
 {return CantVehiculos;}
String TraePlaca(int pos)
 {return ArrPlaca[pos];}
String TraePropietario(int pos)
 {return ArrPropietario[pos];}
String TraeMarca(int pos)
 {return ArrMarca[pos];}
String TraeModelo(int pos)
 {return ArrModelo[pos];}
String TraeFVSOAT(int pos)
 {return ArrFVSOAT[pos]; }
String TraeFVTecnomecanica(int pos)
 {return ArrFVTecnomecanica[pos]; }

    public int getCantVehiculos() {
        return CantVehiculos;
    }

    public void setCantVehiculos(int CantVehiculos) {
        this.CantVehiculos = CantVehiculos;
    }

    public String[] getArrPlaca() {
        return ArrPlaca;
    }

    public void setArrPlaca(String[] ArrPlaca) {
        this.ArrPlaca = ArrPlaca;
    }

    public String[] getArrPropietario() {
        return ArrPropietario;
    }

    public void setArrPropietario(String[] ArrPropietario) {
        this.ArrPropietario = ArrPropietario;
    }

    public String[] getArrMarca() {
        return ArrMarca;
    }

    public void setArrMarca(String[] ArrMarca) {
        this.ArrMarca = ArrMarca;
    }

    public String[] getArrModelo() {
        return ArrModelo;
    }

    public void setArrModelo(String[] ArrModelo) {
        this.ArrModelo = ArrModelo;
    }

    public String[] getArrFVSOAT() {
        return ArrFVSOAT;
    }

    public void setArrFVSOAT(String[] ArrFVSOAT) {
        this.ArrFVSOAT = ArrFVSOAT;
    }

    public String[] getArrFVTecnomecanica() {
        return ArrFVTecnomecanica;
    }

    public void setArrFVTecnomecanica(String[] ArrFVTecnomecanica) {
        this.ArrFVTecnomecanica = ArrFVTecnomecanica;
    }

    
}
