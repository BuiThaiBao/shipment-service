package vn.vti.dtn2504.shipmentservice.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Value("${queue.shipment.queue}")
    private String queueName;

    @Value("${queue.shipment.exchange}")
    private String exchangeName;

    @Value("${queue.shipment.routing-key}")
    private String routingKey;

    // 1. Tạo Queue mới cho Shipment
    @Bean
    public Queue shipmentQueue() {
        return new Queue(queueName, true); // true = durable
    }

    // 2. Khai báo lại Exchange (Để đảm bảo nó tồn tại, dù Mall đã tạo rồi cũng không sao)
    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(exchangeName);
    }

    // 3. BINDING: Đây là bước quan trọng nhất!
    // Nối shipment-queue vào notification-exchange
    @Bean
    public Binding binding(Queue shipmentQueue, TopicExchange exchange) {
        return BindingBuilder.bind(shipmentQueue).to(exchange).with(routingKey);
    }

    // 4. Converter JSON (Bắt buộc để đọc được dữ liệu từ Mall)
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(ConnectionFactory connectionFactory) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConcurrentConsumers(3);
        factory.setMaxConcurrentConsumers(3);
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(new Jackson2JsonMessageConverter());
        return factory;


    }
}
