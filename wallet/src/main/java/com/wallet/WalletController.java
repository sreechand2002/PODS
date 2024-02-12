package com.wallet;

import com.wallet.model.Transaction;
import com.wallet.model.Wallet;
import com.wallet.service.WalletService;
import java.util.Arrays;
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
    try {
      return walletService.getWallet(userid);
    } catch (Exception e) {
      // TODO: handle exception
      throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }
  }

  @PutMapping("/wallets/{user_id}")
  public ResponseEntity<?> updateBalance(
    @PathVariable int user_id,
    @RequestBody Transaction trans
  ) {
    try {
      Wallet wallet;
      try {
        wallet = walletService.getWallet(user_id);
      } catch (Exception e) {
        wallet = new Wallet(user_id, 0);
        walletService.updateWallet(wallet);
        return new ResponseEntity<>(wallet, HttpStatus.OK);
      }

      if (trans.getAction().equalsIgnoreCase("credit")) {
        wallet.setBalance(wallet.getBalance() + trans.getAmount());
        walletService.updateWallet(wallet);
      } else if (trans.getAction().equalsIgnoreCase("debit")) {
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
      System.out.println(Arrays.toString(e.getStackTrace()));
      return new ResponseEntity<>(e.getStackTrace(), HttpStatus.BAD_GATEWAY);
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
