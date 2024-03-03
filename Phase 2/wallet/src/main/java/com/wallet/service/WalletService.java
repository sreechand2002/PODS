package com.wallet.service;

import com.wallet.model.Wallet;
import com.wallet.repository.WalletRepo;
import java.net.HttpURLConnection;
import java.net.URL;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WalletService {
  @Autowired
  WalletRepo walletRepo;

  @Transactional
  public Boolean getuser(int id) {

    URL url;
    try {
      //check if the user is registered
      url = new URL("http://user-service:8080/users/" + id);
      HttpURLConnection connection = (HttpURLConnection) url.openConnection();
      connection.setRequestMethod("GET");
      int responseCode = connection.getResponseCode();
      if (responseCode == HttpURLConnection.HTTP_OK) return true;
      return false;
    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }
  }

  @Transactional
  public Wallet getWallet(int id) {
    if (getuser(id)) return walletRepo.getWallet(id);
    return null;
  }

  @Transactional
  public Wallet updateWallet(Wallet wallet) {
    return walletRepo.save(wallet);
  }

  @Transactional
  public void deleteWalletById(int id) {
    if (walletRepo.findById(id).get() != null) walletRepo.deleteById(id);
  }

  @Transactional
  public void deleteAllWallet() {
    walletRepo.deleteAll();
  }
}
