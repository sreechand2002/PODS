package booking;

import akka.NotUsed;
import akka.actor.typed.ActorRef;
import akka.actor.typed.Behavior;

import akka.http.javadsl.Http;
import akka.http.javadsl.ServerBinding;

import akka.http.javadsl.server.Route;

import booking.actors.BookingActor;

import akka.actor.typed.javadsl.Behaviors;
import akka.actor.typed.ActorSystem;
import booking.routes.*;

import java.net.InetSocketAddress;
import java.util.concurrent.CompletionStage;

public class QuickstartApp {
    // #start-http-server
    static void startHttpServer(Route route, ActorSystem<?> system) {
        CompletionStage<ServerBinding> futureBinding =
            Http.get(system).newServerAt("0.0.0.0", 8080).bind(route);

        futureBinding.whenComplete((binding, exception) -> {
            if (binding != null) {
                InetSocketAddress address = binding.localAddress();
                system.log().info("Server online at http://{}:{}/",
                    address.getHostString(),
                    address.getPort());
            } else {
                system.log().error("Failed to bind HTTP endpoint, terminating system", exception);
                system.terminate();
            }
        });
    }
    // #start-http-server

    public static void main(String[] args) throws Exception {
        //#server-bootstrapping
        Behavior<NotUsed> rootBehavior = Behaviors.setup(context -> {
           
            
            ActorRef<BookingActor.Command> bookingActor =
                    context.spawn(BookingActor.create(), "BookingActor");
            
            TheatreRoutes theatreRoutes = new TheatreRoutes(context.getSystem(), bookingActor);
            ShowRoutes showRoutes = new ShowRoutes(context.getSystem(), bookingActor);
            BookingRoutes bookingRoutes = new BookingRoutes(context.getSystem(), bookingActor);
            AllRoutes allRoutes = new AllRoutes(theatreRoutes, showRoutes, bookingRoutes);
            
            
            startHttpServer(allRoutes.allRoutes(), context.getSystem());
            
            return Behaviors.empty();
        });

        
        ActorSystem.create(rootBehavior, "HelloAkkaHttpServer");
        
    }

}
