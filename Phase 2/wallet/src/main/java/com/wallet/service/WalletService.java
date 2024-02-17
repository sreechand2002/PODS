package com.wallet.service;

import com.wallet.model.Wallet;
import com.wallet.repository.WalletRepo;
import java.net.HttpURLConnection;
import java.net.URL;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WalletService {
  @Autowired
  WalletRepo walletRepo;

  public Boolean getuser(int id) {

    URL url;
    try {
      //check if the user is registered
      url = new URL("http://host.docker.internal:8080/users/" + id);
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

  public Wallet getWallet(int id) {
    if (getuser(id)) return walletRepo.getWallet(id);
    return null;
  }

  public Wallet updateWallet(Wallet wallet) {
    return walletRepo.save(wallet);
  }

  public void deleteWalletById(int id) {
    if (walletRepo.findById(id).get() != null) walletRepo.deleteById(id);
  }

  public void deleteAllWallet() {
    walletRepo.deleteAll();
  }
}
