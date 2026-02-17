package br.com.nectweb.ecommercenw.Crons;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import br.com.nectweb.ecommercenw.entities.Order;
import br.com.nectweb.ecommercenw.enums.StatusOrders;
import br.com.nectweb.ecommercenw.repositories.OrderRepository;

@Component
public class CleanerQuartzJobService implements Job {

	@Autowired
	private OrderRepository orderRepository;

	@Override
	public void execute(JobExecutionContext context) throws JobExecutionException {
		String triggerKey = context.getTrigger().getKey().getName();

		if (triggerKey.equals("triggerCada6Horas")) {
			deleteCartExpired();
		}
	}

	public void deleteCartExpired() {
		List<Order> orders = orderRepository.findAll();
		for (Order x : orders) {
			Duration duration = Duration.between(x.getCreatedAt().toInstant(), Instant.now());
			if (duration.getSeconds() > 86400 && x.getStatusOrder() == StatusOrders.INOPEN) {
				orderRepository.deleteById(x.getId());
			}
		}

	}
}
