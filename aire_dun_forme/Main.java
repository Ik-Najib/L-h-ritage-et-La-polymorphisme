package aire_dun_forme;

abstract class Forme {
    abstract double calculerAire();
}

class Cercle extends Forme {
    double rayon;
    Cercle(double rayon) {
        this.rayon = rayon;
    }
    @Override
    double calculerAire() {
        return Math.PI * rayon * rayon;
    }
}

class Rectangle extends Forme {
    double largeur, hauteur;

    Rectangle(double largeur, double hauteur) {
        this.largeur = largeur;
        this.hauteur = hauteur;
    }
    @Override
    double calculerAire() {
        return largeur * hauteur;
    }
}

class Triangle extends Forme {
    double base, hauteur;

    Triangle(double base, double hauteur) {
        this.base = base;
        this.hauteur = hauteur;
    }
    @Override
    double calculerAire() {
        return (base * hauteur) / 2;
    }
}

public class Main {
    public static void main(String[] args) {
        Forme[] formes = {
                new Cercle(5),
                new Rectangle(4, 6),
                new Triangle(8, 4)
        };
        for (Forme f : formes) {
            System.out.println("Aire: " + f.calculerAire());
        }
    }
}

