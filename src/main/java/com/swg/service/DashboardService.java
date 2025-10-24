package com.swg.service;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.swg.external.AccountClient;
import com.swg.external.CardClient;
import com.swg.model.Card;
import com.swg.model.Dashboard;
import com.swg.repo.UserRepo;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class DashboardService {

    private final CardClient cardClient;
    private final AccountClient accountClient;
    private final UserRepo userRepo;
    private final Executor executor;

    public DashboardService(
            CardClient cardClient,
            AccountClient accountClient,
            UserRepo userRepo,
            @Qualifier("dashboardExecutor") Executor executor
    ) {
        this.cardClient = cardClient;
        this.accountClient = accountClient;
        this.userRepo = userRepo;
        this.executor = executor;
    }

    public Dashboard getDashboard(String userId) {
        
        CompletableFuture<List<Card>> cardsFuture =
                CompletableFuture.supplyAsync(() -> {
                    log.info("[{}] Fetching credit cards for user {}", Thread.currentThread().getName(), userId);
                    return cardClient.getCreditCards(userId);
                }, executor);

        CompletableFuture<Double> balanceFuture =
                CompletableFuture.supplyAsync(() -> {
                    log.info("[{}] Fetching account balance for user {}", Thread.currentThread().getName(), userId);
                    return accountClient.getBalance(userId);
                }, executor);

        CompletableFuture<String> usernameFuture =
                CompletableFuture.supplyAsync(() -> {
                    log.info("[{}] Fetching username for user {}", Thread.currentThread().getName(), userId);
                    return userRepo.getUsername(userId);
                }, executor);

        CompletableFuture<Void> all =
                CompletableFuture.allOf(cardsFuture, balanceFuture, usernameFuture)
                        .orTimeout(5000, TimeUnit.MILLISECONDS);

        try {
            all.join();

            return new Dashboard(
                    usernameFuture.join(),
                    balanceFuture.join(),
                    cardsFuture.join()
            );

        } catch (CompletionException ex) {
            throw new RuntimeException("failed to build dashboard", ex);
        }
    }
}
