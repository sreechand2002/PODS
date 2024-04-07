package booking.actors;

import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import akka.actor.typed.ActorRef;
import akka.actor.typed.Behavior;
import akka.actor.typed.javadsl.AbstractBehavior;
import akka.actor.typed.javadsl.ActorContext;
import akka.actor.typed.javadsl.Behaviors;
import akka.actor.typed.javadsl.Receive;

import booking.actors.BookingActor.Theatres;
import booking.entites.Booking;
import booking.entites.GetBookingsResponse;
import booking.entites.GetShowResponse;
import booking.entites.HasBooking;
import booking.entites.Show;
import booking.entites.ShowList;

public class ShowActor extends AbstractBehavior<ShowActor.Command>{
	
	public sealed interface Command {}
	
	//to remove later
	public final static record GetTheatres(ActorRef<Theatres> replyTo) implements Command {}
	
	public final static record show(int id, int theatre_id, String title, int price, int seats_available) {}
	
	public final static record GetShow(ActorRef<GetShowResponse> replyTo) implements Command {}
	
	public final static record GetShowByTheatreId(ShowList showList,ActorRef<BookingActor.Command> replyTo) implements Command {}
	
	public final static record CreateBooking(Booking booking, ActorRef<Booking> replyTo) implements Command {}
	
	public final static record GetBookings(GetBookingsResponse getBookingsResponse, ActorRef<BookingActor.Command> replyTo) implements Command {}
	
	public final static record DeleteBookings(HasBooking hasBooking, ActorRef<BookingActor.Command> replyTo) implements Command {}
	
	private Show showInfo;
	
	private final List<Booking> bookings = new ArrayList<>();
	
	private static final String USER_SERVICE_URL = "http://host.docker.internal:8080/users/";
    private static final String WALLET_SERVICE_URL = "http://host.docker.internal:8082/wallets";
	
	private ShowActor (ActorContext<Command> context,int id, int theatre_id, String title, int price, int seats_available) {
	    super(context);
	    this.showInfo = new Show(id,theatre_id,title,price,seats_available);
	};
	
	public static Behavior<Command> create(int id, int theatre_id, String title, int price, int seats_available) {
	    return Behaviors.setup(context->new ShowActor(context,id,theatre_id,title,price,seats_available));
	}
	
	@Override
	public Receive<Command> createReceive() {
	    return newReceiveBuilder()
	    		 .onMessage(GetShow.class, this::onGetShow)
	    		 .onMessage(GetShowByTheatreId.class, this::onGetShowByTheatreId)
	    		 .onMessage(CreateBooking.class, this::onCreateBooking)
	    		 .onMessage(GetBookings.class, this::onGetBookings)
	    		 .onMessage(DeleteBookings.class, this::onDeleteBookings)
	    		 .build();
	}
	

	//getting the show details
	private Behavior<Command> onGetShow(GetShow command){
		Show show=new Show(this.showInfo);
		command.replyTo().tell(new GetShowResponse(true,show));
		return this;
	}
	

	//getting the show details by theatre id
	private Behavior<Command> onGetShowByTheatreId(GetShowByTheatreId command){
		ShowList showList = new ShowList(command.showList().getCounter(),
				                         command.showList().getShows(),
				                         command.showList().getReplyTo(),0);
		if(this.showInfo.getTheatreId()==command.showList().getTheatreId()) {
			GetShowResponse showResponse = new GetShowResponse(true,new Show(this.showInfo));
			showList.setShowResponse(showResponse);
		}
		else {
			GetShowResponse showResponse = new GetShowResponse(false,null);
			showList.setShowResponse(showResponse);
		}
		//System.out.printf("send massage to booking\n");
		command.replyTo().tell(new BookingActor.ReturnedShowList(showList));
		return this;
	}
	

	//creating a booking
	private Behavior<Command> onCreateBooking(CreateBooking command){
		if(command.booking().getSeatsBooked()>this.showInfo.getSeatsAvailable()) {
			command.booking().setId(-1);
			command.replyTo().tell(command.booking());
		}
		else {
			int totalPrice = command.booking().getSeatsBooked()*this.showInfo.getPrice();
			//check if user is valid
			try {
				URL url = new URL(USER_SERVICE_URL+command.booking().getUserId());
				HttpURLConnection con = (HttpURLConnection) url.openConnection();
				con.setRequestMethod("GET");
				int code = con.getResponseCode();
				if(code==404) {
					command.booking().setId(-1);
					command.replyTo().tell(command.booking());
					return this;
				}
			}
			catch (IOException e) {
				e.printStackTrace();
			}
			//check if user has sufficient balance and deduct required amount
			try {
				URL url = new URL(WALLET_SERVICE_URL+"/"+command.booking().getUserId());
				HttpURLConnection con = (HttpURLConnection) url.openConnection();
				con.setRequestMethod("PUT");
				con.setRequestProperty("Content-Type", "application/json");
				con.setRequestProperty("Accept", "application/json");
				con.setDoOutput(true);
				String jsonInputString = "{\"action\": \"debit\", \"amount\": "+totalPrice+"}";
				byte[] input = jsonInputString.getBytes("utf-8");
				OutputStream os = con.getOutputStream();
			    os.write(input, 0, input.length);
			    os.flush();
				os.close();
				int code = con.getResponseCode();
				if(code==400) {
					command.booking().setId(-1);
					command.replyTo().tell(command.booking());
					return this;
				}
			}
			catch (IOException e) {
				e.printStackTrace();
			}
			this.bookings.add(command.booking());
			this.showInfo.setSeatsAvailable(this.showInfo.getSeatsAvailable()-command.booking().getSeatsBooked());
			command.replyTo().tell(command.booking());
		}
		return this;
	}
	

	//getting the bookings
	private Behavior<Command> onGetBookings(GetBookings command){
		List<Booking> showBookings = new ArrayList<>();
		for(Booking booking : this.bookings) {
			if(booking.getUserId()==command.getBookingsResponse().getUserId()) {
				showBookings.add(booking);
			}
		}
		GetBookingsResponse getBookingsResponse = new GetBookingsResponse(command.getBookingsResponse().getTotalBookings(),
				                                                         showBookings,
				                                                         command.getBookingsResponse().getCounter(),
				                                                         0,command.getBookingsResponse().getReplyTo());
		command.replyTo().tell(new BookingActor.ReturnedBookingList(getBookingsResponse));
		return this;
	}
	

	//deleting the bookings
	private Behavior<Command> onDeleteBookings(DeleteBookings command){
		List<Booking> bookingsToDelete=new ArrayList<>();
		boolean valid=false;
		for(Booking booking:this.bookings) {
			if(booking.getUserId()==command.hasBooking().getUserId()||command.hasBooking().getUserId()==-1) {
				valid=true;
				bookingsToDelete.add(booking);
				this.showInfo.setSeatsAvailable(this.showInfo.getSeatsAvailable()+booking.getSeatsBooked());
				//update the balance of the user
				int totalPrice = booking.getSeatsBooked()*this.showInfo.getPrice();
				try {
					URL url = new URL(WALLET_SERVICE_URL+"/"+booking.getUserId());
					HttpURLConnection con = (HttpURLConnection) url.openConnection();
					con.setRequestMethod("PUT");
					con.setRequestProperty("Content-Type", "application/json");
					con.setRequestProperty("Accept", "application/json");
					con.setDoOutput(true);
					String jsonInputString = "{\"action\": \"credit\", \"amount\": "+totalPrice+"}";
					byte[] input = jsonInputString.getBytes("utf-8");
					OutputStream os = con.getOutputStream();
				    os.write(input, 0, input.length);
				    os.flush();
					os.close();
					int code = con.getResponseCode();
					if(code==400) {
						System.out.println("error update wallet");
					}
				}
				catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
		this.bookings.removeAll(bookingsToDelete);
		
		if(command.hasBooking().getShowId()!=-1) {
			if(valid) {
				command.hasBooking().getReplyTo().tell(true);
			}
			else {
				command.hasBooking().getReplyTo().tell(false);
			}
		}
		else {
			command.replyTo().tell(new BookingActor.ReturnedDeleteBookings(command.hasBooking(), valid));
		}
		return this;
	}

}
