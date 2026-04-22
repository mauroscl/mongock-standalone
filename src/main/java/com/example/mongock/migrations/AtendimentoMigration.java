package com.example.mongock.migrations;

import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.ReplaceOptions;
import io.mongock.api.annotations.ChangeUnit;
import io.mongock.api.annotations.Execution;
import io.mongock.api.annotations.RollbackExecution;
import org.bson.Document;

@ChangeUnit(id = "sample-seed-002", order = "002", author = "copilot")
public class AtendimentoMigration {

  @Execution
  public void execute(MongoDatabase database) {
    Document marker = new Document("_id", "mauroscl").append("nome", "Mauro Leal");
    database
        .getCollection("usuario")
        .replaceOne(new Document("_id", "mauroscl"), marker, new ReplaceOptions().upsert(true));
  }

  @RollbackExecution
  public void rollback(MongoDatabase database) {
    database.getCollection("usuario").deleteOne(new Document("_id", "mauroscl"));
  }
}
