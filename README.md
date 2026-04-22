# Mongock Standalone com Gradle

Projeto Java com Mongock standalone, migration de exemplo e task Gradle dedicada para execução.

## Task Gradle

```bash
gradle runMongock
```

## Verificação do resultado
```mongosh
db.mongockChangeLog.find().pretty()
```

```mongosh
db.usuario.find().pretty()
```