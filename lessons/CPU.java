package lessons;

public class CPU {
    String cpuName;
    int core;

    CPU(String cpuName, int core ){
        this.cpuName = cpuName;
        this.core = core;

    }
    void displayCPU(){
        System.out.println("lessons.CPU: " + cpuName);
        System.out.println("Cores: " + core);
    }
}
