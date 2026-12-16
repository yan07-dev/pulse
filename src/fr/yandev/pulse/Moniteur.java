package fr.yandev.pulse;

public class Moniteur {
    public static void main(String[] args) throws InterruptedException {
     
        Composants cpu = new Cpu("CPU");
        Ram ram = new Ram("RAM");
        while (true) { 
                Thread.sleep(1000);
                System.out.println("-----------PULSE-----------");
                System.out.println(cpu.getNom() + " : " + cpu.getPourcentage() + " %");
                System.out.println(ram.getNom() + " : " + ram.getPourcentage() + " %");
                System.out.println(ram.getNom() + " : " + ram.sizeRAM());
        }


    }

}
