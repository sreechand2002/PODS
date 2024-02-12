package com.wallet.repository;

//repository that extends CrudRepository
import com.wallet.model.Wallet;
import org.springframework.data.repository.CrudRepository;

public interface WalletRepo extends CrudRepository<Wallet, Integer> {}
