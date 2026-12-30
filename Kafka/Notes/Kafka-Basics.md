# \# Kafka Basics

# 

# \## 1. What is Apache Kafka?

# 

# Apache Kafka is a distributed event streaming platform used to publish, store, and consume messages (events) between applications.

# 

# It enables asynchronous communication between services and supports high-throughput, fault-tolerant data streaming.

# 

# \## 2. Core Components

# 

# \- \*\*Producer:\*\* An application that publishes messages to Kafka topics.

# \- \*\*Consumer:\*\* An application that reads messages from Kafka topics.

# \- \*\*Topic:\*\* A logical category used to organize messages.

# \- \*\*Partition:\*\* A topic is divided into partitions to support scalability and parallel processing.

# \- \*\*Broker:\*\* A Kafka server that stores and serves messages.

# \- \*\*Consumer Group:\*\* A group of consumers that work together to process messages from a topic. Each partition is assigned to only one active consumer within the group at a time.

# \- \*\*Offset:\*\* A sequential identifier that represents a message's position within a partition.

