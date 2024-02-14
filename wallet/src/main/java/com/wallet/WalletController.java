package com.wallet;

import com.wallet.model.Transaction;
import com.wallet.model.Wallet;
import com.wallet.service.WalletService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class WalletController {
  @Autowired
  WalletService walletService;

  @GetMapping("/wallets/{userid}")
  private Wallet getWallet(@PathVariable("userid") int userid) {
	  Wallet wallet = walletService.getWallet(userid);
	  if(wallet!=null)
		  return wallet;
	  else 
		  throw new ResponseStatusException(HttpStatus.NOT_FOUND);
   
  }

  @PutMapping("/wallets/{user_id}")
  public ResponseEntity<?> updateBalance(
    @PathVariable int user_id,
    @RequestBody Transaction trans
  ) {
//	  String action = trans.getAction();
//	  if(!walletService.getuser(user_id))
//		  return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
//	  else {
//		  Wallet wallet = walletService.getWallet(user_id);
//		  if(wallet == null && action.equalsIgnoreCase("credit")) {
//			  wallet = new Wallet(user_id,trans.getAmount());
//			  walletService.updateWallet(wallet);
//			  return new ResponseEntity<>(wallet,HttpStatus.OK);
//		  }
//		  else if(wallet == null && action.equalsIgnoreCase("debit")) {
//			  wallet = new Wallet(user_id,0);
//			  walletService.updateWallet(wallet);
//			  return new ResponseEntity<>(wallet,HttpStatus.OK);
//		  }
//		  else if(wallet !=null) {
//			  if(action.equalsIgnoreCase("credit")) {
//				wallet.setBalance(wallet.getBalance() + trans.getAmount());
//		        walletService.updateWallet(wallet);
//				  return new ResponseEntity<>(wallet,HttpStatus.OK);
//			  }
//			  else if(action.equalsIgnoreCase("debit")) {
//				  if (trans.getAmount() > wallet.getBalance()) {
//			          return new ResponseEntity<>(
//			            "Insufficient Balance",
//			            HttpStatusCode.valueOf(400)
//			          );
//			        } else {
//			          wallet.setBalance(wallet.getBalance() - trans.getAmount());
//			          walletService.updateWallet(wallet);
//			           return new ResponseEntity<>(wallet,HttpStatus.OK);
//			        }
//		  }
//	  }
//		  return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    String action = trans.getAction();
    Wallet wallet = walletService.getWallet(user_id);
    if (walletService.getuser(user_id) == false) {
      return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }
    try {
      if (walletService.getuser(user_id) && wallet == null) {
        if (action.equalsIgnoreCase("credit")) {
          wallet = new Wallet(user_id, trans.getAmount());
          walletService.updateWallet(wallet);
          return new ResponseEntity<>(wallet, HttpStatus.OK);
        } else {
          wallet = new Wallet(user_id, 0);
          walletService.updateWallet(wallet);
          return new ResponseEntity<>(wallet, HttpStatus.OK);
        }
      } else if (trans.getAction().equalsIgnoreCase("credit") && wallet != null) {
        wallet.setBalance(wallet.getBalance() + trans.getAmount());
        walletService.updateWallet(wallet);
      } else if (trans.getAction().equalsIgnoreCase("debit") && wallet != null) {
        if (trans.getAmount() > wallet.getBalance()) {
          return new ResponseEntity<>(
            "Insufficient Balance",
            HttpStatusCode.valueOf(400)
          );
        } else {
          wallet.setBalance(wallet.getBalance() - trans.getAmount());
          walletService.updateWallet(wallet);
        }
      }

      return new ResponseEntity<>(wallet, HttpStatus.OK);
    } catch (Exception e) {
      
      return new ResponseEntity<>(e.getStackTrace(), HttpStatus.BAD_REQUEST);
    }
  }
  

  @DeleteMapping("/wallets/{userid}")
  private void deleteWalletById(@PathVariable("userid") int userid) {
    try {
      walletService.deleteWalletById(userid);
    } catch (Exception e) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }
  }

  @DeleteMapping("/wallets")
  private void deleteAllWallet() {
    walletService.deleteAllWallet();
  }
}
