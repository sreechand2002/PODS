package booking.routes;

import static akka.http.javadsl.server.Directives.*;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import akka.http.javadsl.server.Route;


public class AllRoutes {

	   private final static Logger log = LoggerFactory.getLogger(AllRoutes.class);
	   private final TheatreRoutes theatreRoutes;
	   private final ShowRoutes showRoutes;
	   private final BookingRoutes bookingRoutes;
	   //private final Duration askTimeout;
	   //private final Scheduler scheduler;
	   
	   public AllRoutes(TheatreRoutes theatreRoutes , ShowRoutes showRoutes, BookingRoutes bookingRoutes) {
		   this.theatreRoutes = theatreRoutes;
		   this.showRoutes = showRoutes;
		   this.bookingRoutes = bookingRoutes;
		   //scheduler = system.scheduler();
		   //askTimeout = system.settings().config().getDuration("my-app.routes.ask-timeout");
	   }
	   
	   public Route allRoutes() {
		   return 
			  concat(
				  pathPrefix("theatres", () -> this.theatreRoutes.theatreRoutes()),
				  concat(pathPrefix("bookings", () -> this.bookingRoutes.bookingRoutes()),
				         pathPrefix("shows", ()-> this.showRoutes.showRoutes())
				         )
			         );
	   }
	   
}
