package lessons;

public class Computer {
    String compName;
    CPU cpu;

    Computer(String compName){
        this.compName = compName;
    cpu = new CPU("Intel i9", 8);
    }
    void showComputer(){

        System.out.println("lessons.Computer Name: " + compName);
        cpu.displayCPU();

    }
}
