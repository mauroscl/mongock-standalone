package com.example.mongock;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import io.mongock.driver.mongodb.sync.v4.driver.MongoSync4Driver;
import io.mongock.runner.core.executor.MongockRunner;
import io.mongock.runner.standalone.MongockStandalone;

public final class MongockStandaloneApplication {

  private MongockStandaloneApplication() {
  }

  public static void main(String[] args) {
    try (MongoClient mongoClient = MongoClients.create("mongodb://localhost:27017/mongock?retryWrites=false&directConnection=true")) {
      MongoSync4Driver driver = MongoSync4Driver
              .withDefaultLock(mongoClient, "mongock");
      driver.setMigrationRepositoryName("mongockCustomChangeLog");
      driver.setLockRepositoryName("mongockCustomLock");
      driver.disableTransaction();
      MongockRunner runner =
          MongockStandalone.builder()
              .setDriver(driver)
              .addMigrationScanPackage("com.example.mongock.migrations")
              .buildRunner();

      runner.execute();
      System.out.println("Mongock migrations finished successfully.");
    }
  }
}
