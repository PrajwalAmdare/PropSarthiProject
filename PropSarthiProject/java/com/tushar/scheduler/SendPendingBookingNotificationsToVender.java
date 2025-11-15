package com.tushar.scheduler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

//import com.tushar.controller.BookingController;

@Component
public class SendPendingBookingNotificationsToVender {
	 private static final Logger logger = LoggerFactory.getLogger(SendPendingBookingNotificationsToVender.class);

	// BookingController bookingController = new BookingController();
	 
	    //@Scheduled(fixedRate = 600000)  // Executes every 10 minutes (600,000 ms)
	 
//	    @Scheduled(cron = "0 */1 * * * *")  // Runs every 10 minutes
//	    public void executeTask() {
//	        logger.info("TBI Scheduled task executed at:", System.currentTimeMillis());
//	        try {
//	        	//bookingController.SendPendingBookingNotificationsToVenderNOW(10);//distance 10km
//	        }catch (Exception e) {
//				System.out.println("e >"+e);
//			}
//	    }
}
