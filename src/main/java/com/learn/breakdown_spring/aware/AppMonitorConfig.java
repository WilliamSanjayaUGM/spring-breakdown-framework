package com.learn.breakdown_spring.aware;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

/**
 * BeanNameAware: Output akan mencetak mysqlMonitor dan oracleMonitor. Tanpa interface ini, kelas ConnectionMonitor tidak akan tahu ia dipanggil sebagai apa di dalam Spring.
	BeanFactoryAware: Output akan menunjukkan HashCode yang berbeda untuk setiap tugas. Ini membuktikan bahwa JobScheduler berhasil menciptakan objek baru setiap kali dibutuhkan, bukan menggunakan objek yang sama terus-menerus.
 */
@Configuration
public class AppMonitorConfig {
	
	// DAFTARKAN BEAN YANG SAMA DENGAN NAMA BERBEDA
    @Bean
    public ConnectionMonitor mysqlMonitor() { return new ConnectionMonitor(); }

    @Bean
    public ConnectionMonitor oracleMonitor() { return new ConnectionMonitor(); }
    
    @Bean
    @Scope("prototype") // Pastikan Task adalah prototype
    public ExportTask exportTask() { return new ExportTask(); }
    
    public static void main(String[] args) {
    	AnnotationConfigApplicationContext ctx = 
    			new AnnotationConfigApplicationContext(AppMonitorConfig.class);
    	
    	// Uji BeanNameAware
        ctx.getBean("mysqlMonitor", ConnectionMonitor.class).reportStatus();
        ctx.getBean("oracleMonitor", ConnectionMonitor.class).reportStatus();
        
        // Uji BeanFactoryAware
        JobScheduler scheduler = ctx.getBean(JobScheduler.class);
        scheduler.schedule("Data_User_A");
        scheduler.schedule("Data_User_B");
        
        ctx.close();
    }
}
