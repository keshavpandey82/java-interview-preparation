\# Kafka Basics



\## 1. What is Apache Kafka?



Apache Kafka is a distributed event streaming platform used to publish, store, and consume messages (events) between applications.



It enables asynchronous communication between services and supports high-throughput, fault-tolerant data streaming.



\## 2. Core Components



\- Producer: An application that publishes messages to Kafka topics.

\- Consumer: An application that reads messages from Kafka topics.

\- Topic: A logical category used to organize messages.

\- Partition: A topic is divided into partitions to support scalability and parallel processing.

\- Broker: A Kafka server that stores and serves messages.

\- Consumer Group: A group of consumers that work together to process messages from a topic. Each partition is assigned to only one active consumer within the group at a time.

\- Offset: A sequential identifier that represents a message's position within a partition.



\## 3. Important Concepts



\- Messages are stored in topics and distributed across partitions.

\- Messages within a partition are ordered.

\- Messages with the same key are generally sent to the same partition, provided the partition count and partitioning strategy remain unchanged.

\- Multiple consumers in the same consumer group can process different partitions in parallel.

\- Different consumer groups independently consume messages from the same topic.

\- The number of partitions determines the maximum number of consumers that can actively process partitions in parallel within a consumer group.

\- Kafka retains messages for a configured retention period, even after consumers read them.

\- Consumers track their reading progress using offsets.

\- Kafka supports message replay by allowing consumers to read previously stored messages again.

