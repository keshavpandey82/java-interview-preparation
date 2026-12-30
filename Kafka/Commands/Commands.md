
# Kafka Commands (Docker)

## 1. Check Running Containers

```powershell
docker ps
```

## 2. Start Kafka Container

```powershell
docker start kafka
```

## 3. Create a Topic

```powershell
docker exec -it kafka /opt/kafka/bin/kafka-topics.sh --create --topic orders --partitions 3 --replication-factor 1 --bootstrap-server localhost:9092
```

## 4. List Topics

```powershell
docker exec -it kafka /opt/kafka/bin/kafka-topics.sh --list --bootstrap-server localhost:9092
```

## 5. Describe a Topic

```powershell
docker exec -it kafka /opt/kafka/bin/kafka-topics.sh --describe --topic orders --bootstrap-server localhost:9092
```

## 6. Start Producer

```powershell
docker exec -it kafka /opt/kafka/bin/kafka-console-producer.sh --topic orders --bootstrap-server localhost:9092
```

## 7. Start Consumer

```powershell
docker exec -it kafka /opt/kafka/bin/kafka-console-consumer.sh --topic orders --from-beginning --bootstrap-server localhost:9092
```

## 8. Start Consumer with Consumer Group

```powershell
docker exec -it kafka /opt/kafka/bin/kafka-console-consumer.sh --topic orders --group order-group --bootstrap-server localhost:9092
```
