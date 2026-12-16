package fr.yandev.pulse;
import com.sun.management.OperatingSystemMXBean;
import java.lang.management.ManagementFactory;
import java.math.BigDecimal;
import java.math.RoundingMode;
public class Cpu extends Composants{
    
    private final OperatingSystemMXBean pourcentage;


    public Cpu(String nom){
        super(nom);
        this.pourcentage = (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();
    }
    
    @Override
    public double getPourcentage(){
        double conso = this.pourcentage.getCpuLoad() * 100;
        return BigDecimal.valueOf(conso).setScale(1, RoundingMode.HALF_UP).doubleValue();
    }

}
