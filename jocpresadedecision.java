package Programacio;

import java.util.Scanner;

public class jocpresadedecision {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean llanterna = false;
        boolean estaviu = true;

        System.out.println("Hi havia una vegada un explorador en la selva que anava a explorar la ciutat perduda de Mojeo");
        System.out.println("L'explorador amb el nom Indiana, buscava la pedra perduda entre les ruïnes d'aquesta ciutat");
        System.out.println("Després d'un viatge de 3 hores, el cotxe es queda sense bateria");

        System.out.println("S'ha quedat sense bateria el cotxe, què faràs?");
        System.out.println("1. Sortir del cotxe");
        System.out.println("2. Posar-se antimosquits i sortir del cotxe");
        int opcio1 = scanner.nextInt();

        if (opcio1 == 1) {
            System.out.println("Surts sense protecció i els mosquits et piquen");
            System.out.println("Mor per les picades de mosquits. Final tràgic");
            estaviu = false;
        } else if (opcio1 == 2) {
            System.out.println("Et poses antimosquits i surts del cotxe amb seguretat");
        } else {
            System.out.println("Opció invàlida");
            estaviu = false;
        }

        if (estaviu) {
            System.out.println("Al sortir del cotxe et trobes amb un objecte misteriós, l'agafes?");
            System.out.println("1. Sí");
            System.out.println("2. No");
            int opcio2 = scanner.nextInt();

            if (opcio2 == 1) {
                System.out.println("Has agafat una llanterna");
                llanterna = true;
            } else {
                System.out.println("Decideixes no agafar res");
            }
        }

        if (estaviu) {
            System.out.println("Veus una piràmide amb un túnel fosc, què faràs?");
            System.out.println("1. Entrar al túnel");
            System.out.println("2. No entrar al túnel i tornar al cotxe");
            int opcio3 = scanner.nextInt();

            if (opcio3 == 1 && llanterna) {
                System.out.println("Entres al túnel amb la llanterna i evites una trampa mortal");
            } else if (opcio3 == 1 && !llanterna) {
                System.out.println("Entra sense llanterna i cau en una trampa per tant mors");
                estaviu = false;
            } else if (opcio3 == 2) {
                System.out.println("Tornes al cotxe però no pots marxar. Mor per falta de recursos");
                estaviu = false;
            } else {
                System.out.println("Opció invàlida");
                estaviu = false;
            }
        }

        if (estaviu) {
            System.out.println("Arribes a la sala secreta. Veus la pedra perduda brillant");
            System.out.println("Però el lloc comença a derrumbarse, què fas?");
            System.out.println("1. Agafar la pedra i sortir corrents");
            System.out.println("2. Agafar la pedra i sortir tranquil·lament");
            System.out.println("3. No agafar la pedra i sortir corrents");
            int opcio4 = scanner.nextInt();

            switch (opcio4) {
                case 1:
                    System.out.println("Surt corrents amb la pedra i aconsegueix escapar");
                    System.out.println("Amb la pedra pot recarregar el cotxe i tornar a casa");
                    break;
                case 2:
                    System.out.println("Surt massa lent. Tot s'esfondra i mors");
                    break;
                case 3:
                    System.out.println("Escapa amb vida però sense la pedra no pot recarregar el cotxe");
                    System.out.println("Morirà per falta de recursos");
                    break;
                default:
                    System.out.println("Opció invàlida");
                    break;
            }
        }

        scanner.close();
    }
}