package com.wallet.repository;

//repository that extends CrudRepository
import com.wallet.model.Wallet;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

public interface WalletRepo extends CrudRepository<Wallet, Integer> {
  @Query(nativeQuery = true, value = "Select * from WALLET where USER_ID=:id")
  public Wallet getWallet(@Param("id") Integer id);
}
