package com.example.service;

import com.example.models.BookingReq;
import com.example.models.Bookings;
import com.example.models.Show;
import com.example.models.Theatre;
import com.example.models.Wallet;
import com.example.repository.bookingRepository;
import com.example.repository.showRepository;
import com.example.repository.theatreRepository;
import jakarta.annotation.PostConstruct;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Lock;
import jakarta.persistence.LockModeType;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Isolation;

@Service
public class bookingService {
  @Autowired
  theatreRepository theatresRepository;

  @Autowired
  showRepository showsRepository;

  @Autowired
  bookingRepository bookingsRepository;

  //Populating the H2 DB with csv values
  @PostConstruct
  public void initializeTheatreList() {
    File file = new File("theatres.csv.txt");

    try (Scanner sc = new Scanner(file)) {
      sc.nextLine();
      while (sc.hasNextLine()) {
        String line = sc.nextLine();
        String[] values = line.split(",");
        Theatre th = new Theatre(Integer.parseInt(values[0]), values[1], values[2]);

        theatresRepository.save(th);
      }
    } catch (NumberFormatException e) {
      e.printStackTrace();
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }
    
    file = new File("shows.csv.txt");

    try (Scanner sc = new Scanner(file)) {
      sc.nextLine();
      while (sc.hasNextLine()) {
        String line = sc.nextLine();
        String[] values = line.split(",");
        
        Show sh = new Show(
          Integer.parseInt(values[0]),
          values[2],
          Integer.parseInt(values[3]),
          Integer.parseInt(values[4]),
          Integer.parseInt(values[1])
        );
        showsRepository.save(sh);
      }
    } catch (NumberFormatException e) {
      e.printStackTrace();
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }
  }

  @Transactional(isolation=Isolation.SERIALIZABLE)
  @Lock(LockModeType.PESSIMISTIC_WRITE)
  public Theatre getTheatreById(int id) {
    return theatresRepository.findById(id).get();
  }

  @Transactional(isolation=Isolation.SERIALIZABLE)
  @Lock(LockModeType.PESSIMISTIC_WRITE)
  public List<Theatre> getAllTheatre() {
    List<Theatre> theatre = new ArrayList<Theatre>();
    theatresRepository.findAll().forEach(theatre1 -> theatre.add(theatre1));
    return theatre;
  }

  @Transactional(isolation=Isolation.SERIALIZABLE)
  @Lock(LockModeType.PESSIMISTIC_WRITE)
  public List<Show> getShowByTheatre(int id) {
    if (
      theatresRepository.findById(id).get() != null
    ) return showsRepository.getShowByTheatre(id);
    return null;
  }

  @Transactional(isolation=Isolation.SERIALIZABLE)
  @Lock(LockModeType.PESSIMISTIC_WRITE)
  public Show getShowById(int id) {
    return showsRepository.findById(id).get();
  }

  @Transactional(isolation=Isolation.SERIALIZABLE)
  @Lock(LockModeType.PESSIMISTIC_WRITE)
  public List<Bookings> getBookingsByUser(int id) {
	//check if user exists 
	URL url;
	    try {
	      url = new URL("http://user-service:8080/users/" + id);
	      HttpURLConnection connection = (HttpURLConnection) url.openConnection();
	      connection.setRequestMethod("GET");
	      int responseCode = connection.getResponseCode();

	      if (responseCode == HttpURLConnection.HTTP_OK) return (List<Bookings>) bookingsRepository.getBookingsByUser(id);
		}
		catch (Exception e){
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
		}
		return null;
    
  }



  @Transactional(isolation=Isolation.SERIALIZABLE)
  @Lock(LockModeType.PESSIMISTIC_WRITE)
  public void bookings(BookingReq book) {
	  URL url;
	    try {
			//check if user exist 
	      url = new URL("http://user-service:8080/users/" + book.getUser_id());
	      HttpURLConnection connection = (HttpURLConnection) url.openConnection();
	      connection.setRequestMethod("GET");
	      int responseCode = connection.getResponseCode();

	      if (responseCode != HttpURLConnection.HTTP_OK) throw new Exception(
	        "user not registered"
	      );


		//   url = new URL("https://wallet-service:8082/wallets/"+book.getUser_id());
		//   HttpURLConnection con = (HttpURLConnection) url.openConnection();
		//   con.setRequestMethod("GET");
		//   responseCode = con.getResponseCode();
		//   if(responseCode != HttpURLConnection.HTTP_OK) throw new Exception("user doesnt have a wallet");

		  //check if show exists

	      Show show = getShowById(book.getShow_id());
	      if (show == null) 
		  	throw new Exception("Invalid show"); 
		  else if (show.getSeats_available() < book.getSeats_booked()) 
		  	throw new Exception("Insufficient seats"); 
		  else {
			//Reduce the no of seats booked
	        show.setSeats_available(show.getSeats_available() - book.getSeats_booked());
	        showsRepository.save(show);
	        String url1 = "http://wallet-service:8082/wallets/" + book.getUser_id();
	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_JSON);

	        Integer price = (Integer) (show.getPrice() * book.getSeats_booked());
	        Map<String, String> requestBody = new HashMap<>();
	        requestBody.put("action", "debit");
	        requestBody.put("amount", price.toString());

			//setting up request for the wallet service
	        HttpEntity<Map<String, String>> requestEntity = new HttpEntity<>(
	          requestBody,
	          headers
	        );

	        RestTemplate restTemplate = new RestTemplate();
			
			//updating wallet amount 
	        ResponseEntity<Wallet> responseEntity = restTemplate.exchange(
	          url1,
	          HttpMethod.PUT,
	          requestEntity,
	          Wallet.class
	        );
	        Wallet wallet = responseEntity.getBody();
	        System.out.println(wallet.getBalance());
	        
			//saving the bookings details to the database
	        Bookings bookings = new Bookings(book.getSeats_booked(),book.getUser_id(),show);
	        bookingsRepository.save(bookings);
	      }
	    } catch (Exception e) {
	      throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
	    }
   
  }

  @Transactional(isolation=Isolation.SERIALIZABLE)
  @Lock(LockModeType.PESSIMISTIC_WRITE)
  public boolean deleteBookingById(int id) {
	try {
		List<Bookings> bookings = getBookingsByUser(id);
		boolean ans=false;
		System.out.println(bookings);
		if(!bookings.isEmpty())
		ans=true;
		for(Bookings B: bookings) {
			returnMoney(B);
		}
		bookingsRepository.deleteBookingById(id);
		return ans;
	} catch (Exception e) {
		throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
	}
  }
  
  @Transactional(isolation=Isolation.SERIALIZABLE)
  @Lock(LockModeType.PESSIMISTIC_WRITE)
  public boolean deleteUserShow(int userid, int showid) {
	try {
		boolean c = false;
		List<Bookings> bookings = getBookingsByUser(userid);
		if(!bookings.isEmpty()) {
		  for(Bookings B: bookings) {
			Show show = B.getShows();
			System.out.println(B.getId());
			if(show.getId() == showid) {
				returnMoney(B);  
			   	c= true;
			}		 
		}
	}
	if(c)
		bookingsRepository.deleteUserShow(userid,showid);
	return c;
	} catch (Exception e) {
		throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
	}
	   
  }

  @Transactional(isolation=Isolation.SERIALIZABLE)
  @Lock(LockModeType.PESSIMISTIC_WRITE)
  public void deleteAllBookings() {
	  List<Bookings> bookings = (List<Bookings>)bookingsRepository.findAll();
	  for(Bookings B: bookings) {
		  returnMoney(B);
	  }
	  bookingsRepository.deleteAll();
  }


  
  //fucntion to return money and seats back to the user wallet and seat pool respectively
  public void returnMoney(Bookings B) {
	
		  int s = B.getSeats_Booked();
		  Show show = B.getShows();
		  Integer amt = show.getPrice()*s;
		  System.out.println(B.getUser_id());
		  String url1 = "http://wallet-service:8082/wallets/" + B.getUser_id();
	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_JSON);

	        
	        Map<String, String> requestBody = new HashMap<>();
	        requestBody.put("action", "credit");
	        requestBody.put("amount", amt.toString());

	        HttpEntity<Map<String, String>> requestEntity = new HttpEntity<>(
	          requestBody,
	          headers
	        );

	        RestTemplate restTemplate = new RestTemplate();

	        @SuppressWarnings("null")
			ResponseEntity<Wallet> responseEntity = restTemplate.exchange(
	          url1,
	          HttpMethod.PUT,
	          requestEntity,
	          Wallet.class
	        );
		  show.setSeats_available(show.getSeats_available()+s);
		  showsRepository.save(show);
	  }
  
}
