package com.example.mongock.migrations;

import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.ReplaceOptions;
import io.mongock.api.annotations.ChangeUnit;
import io.mongock.api.annotations.Execution;
import io.mongock.api.annotations.RollbackExecution;
import org.bson.Document;

@ChangeUnit(id = "sample-seed-001", order = "001", author = "copilot")
public class SampleMigration {

  @Execution
  public void execute(MongoDatabase database) {
    Document marker = new Document("_id", "seed:sample").append("createdBy", "mongock");
    database
        .getCollection("seed_data")
        .replaceOne(new Document("_id", "seed:sample"), marker, new ReplaceOptions().upsert(true));
  }

  @RollbackExecution
  public void rollback(MongoDatabase database) {
    database.getCollection("seed_data").deleteOne(new Document("_id", "seed:sample"));
  }
}
