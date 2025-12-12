/**
 * KafkaConsumerTest.groovy
 *
 * Simple Kafka consumer example for testing. This can be used as a Groovy script in Katalon
 * after adding kafka-clients and slf4j jars into the Drivers folder.
 *
 * Adjust bootstrapServers, topic and groupId to your environment.
 */

import org.apache.kafka.clients.consumer.ConsumerConfig
import org.apache.kafka.clients.consumer.KafkaConsumer
import org.apache.kafka.clients.consumer.ConsumerRecords
import org.apache.kafka.clients.consumer.ConsumerRecord

import java.time.Duration
import java.util.Properties
import java.util.Collections

String bootstrapServers = "localhost:9092"
String topic = "test-topic"
String groupId = "katalon-consumer-group"

// Consumer properties
Properties props = new Properties()
props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers)
props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, "org.apache.kafka.common.serialization.StringDeserializer")
props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, "org.apache.kafka.common.serialization.StringDeserializer")
props.put(ConsumerConfig.GROUP_ID_CONFIG, groupId)
props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest")
props.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, "true")

KafkaConsumer<String, String> consumer = new KafkaConsumer<>(props)
consumer.subscribe(Collections.singletonList(topic))

println("Subscribed to topic: " + topic)

// Poll for messages (run for a limited time)
long endTime = System.currentTimeMillis() + 15000 // run 15 sec
while (System.currentTimeMillis() < endTime) {
    ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(1000))
    for (ConsumerRecord<String, String> record : records) {
        println("Received message: offset=" + record.offset() + " key=" + record.key() + " value=" + record.value())
    }
}

consumer.close()
println("Consumer finished.")
