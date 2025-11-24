package employer_et_salaires;

abstract class Employee {
    String nom;
    double salairebase;

    Employee(String nom, double salairebase){
            this.nom = nom;
            this.salairebase = salairebase;
    }
    abstract double calculerSalaire();

}
class Employeehoraire extends Employee{
    int heuresTravaillees;
    double tauxHoraire;

    Employeehoraire(String nom, double salairebase, int heuresTravaillees, double tauxHoraire){
        super(nom, salairebase);
        this.heuresTravaillees = heuresTravaillees;
        this.tauxHoraire = tauxHoraire;

    }
    @Override
    double calculerSalaire(){
        return salairebase + (heuresTravaillees * tauxHoraire);
    }
}

class Employeecommision extends Employee {
    double ventes;
    double commission;

    Employeecommision(String nom, double salairebase, double ventes, double commission) {
        super(nom, salairebase);
        this.ventes = ventes;
        this.commission = commission;
    }

    @Override
    double calculerSalaire() {
        return salairebase + (ventes * commission);
    }
}


public class Main{
    public static void main(String[] args){
        Employee[] employees = {
                new Employeehoraire("Gamal", 0, 72, 12),
                new Employeecommision("jasmine", 17000, 108000, 0.5)
                };
        for(Employee e : employees){
            System.out.println("salaire Totale: " + e.calculerSalaire());
            System.out.println();
        }
    }
}


