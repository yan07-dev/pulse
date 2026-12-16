package fr.yandev.pulse;
import com.sun.management.OperatingSystemMXBean;
import java.lang.management.ManagementFactory;
import java.math.BigDecimal;
import java.math.RoundingMode;
public class Ram extends Composants{

    private final OperatingSystemMXBean pourcentage;

    public Ram(String nom){
        super(nom);
        this.pourcentage = (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();
    }
    @Override
    public double getPourcentage(){
        double conso = (double) (this.pourcentage.getTotalMemorySize() - this.pourcentage.getFreeMemorySize()) / this.pourcentage.getTotalMemorySize() *100;
        return BigDecimal.valueOf(conso).setScale(1, RoundingMode.HALF_UP).doubleValue();
    }

    public String sizeRAM(){
        double conso1 = (double) this.pourcentage.getFreeMemorySize() / 1024 / 1024 / 1024; 
        double conso2 = (double) this.pourcentage.getTotalMemorySize() / 1024  / 1024 / 1024;
        return BigDecimal.valueOf(conso1).setScale(1,RoundingMode.HALF_UP).doubleValue() + " Go / " + 
        BigDecimal.valueOf(conso2).setScale(1,RoundingMode.HALF_UP).doubleValue() + " Go";
    }

}
