package br.com.nectweb.ecommercenw.config;

import org.quartz.CronScheduleBuilder;
import org.quartz.JobBuilder;
import org.quartz.JobDetail;
import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import br.com.nectweb.ecommercenw.Crons.CleanerQuartzJobService;

@Configuration
public class QuartzConfig {

    @Bean
    public JobDetail jobDetail() {
        return JobBuilder.newJob(CleanerQuartzJobService.class)
                         .withIdentity("jobLimpeza", "grupoDeLimpeza")
                         .storeDurably()
                         .build();
    }

    @Bean
    public Trigger triggerCada6Horas(JobDetail jobDetail) {
        return TriggerBuilder.newTrigger()
                             .forJob(jobDetail)
                             .withIdentity("triggerCada6Horas", "grupoDeLimpeza")
                             .withSchedule(CronScheduleBuilder.cronSchedule("0 0 0/6 * * ?"))
                             .build();
    }
}