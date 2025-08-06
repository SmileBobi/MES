//package cn.com.pinai.service.mq;
//
//import cn.com.pinai.service.transaction.TransactionPostProcessor;
//import cn.hutool.json.JSONUtil;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.amqp.core.AmqpTemplate;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;
//
//@Component
//@Slf4j
//public class MessageProducer {
//
//    @Autowired
//    private AmqpTemplate amqpTemplate;
//    @Autowired
//    private TransactionPostProcessor transactionPostProcessor;
//
//    /**
//     * 发送消息
//     *
//     * @param routeKey 路由键
//     * @param message  消息体
//     */
//    public void sendMessage(String routeKey, Object message) {
//        log.info("发送消息 routeKey [ {} ]，消息体 [ {} ]", routeKey, JSONUtil.toJsonStr(message));
//        amqpTemplate.convertAndSend(MqExchangeConstant.DEFAULT_EXCHANGE, routeKey, message);
//    }
//
//    /**
//     * 事务提交之后，发送消息
//     *
//     * @param routeKey 路由键
//     * @param message  消息体
//     */
//    public void sendMessageAfterCommit(String routeKey, Object message) {
//        transactionPostProcessor.afterCommit(() -> this.sendMessage(routeKey, message));
//    }
//
//
//    /**
//     * 发送延迟消息
//     *
//     * @param routeKey   路由键
//     * @param message    消息体
//     * @param delayTimes 延迟时间，单位：毫秒 ms
//     */
//    public void sendDelayMessage(String routeKey, Object message, final long delayTimes) {
//        log.info("发送延时消息 routeKey [ {} ]，延时时间[ {} ],消息体 [ {} ]", routeKey, delayTimes, JSONUtil.toJsonStr(message));
//        amqpTemplate.convertAndSend(MqExchangeConstant.DELAY_EXCHANGE, routeKey, message, messagePostProcessor -> {
//            messagePostProcessor.getMessageProperties().setHeader("x-delay", delayTimes);
//            return messagePostProcessor;
//        });
//    }
//
//    /**
//     * 事务提交后发送延迟消息
//     *
//     * @param routeKey   路由键
//     * @param message    消息体
//     * @param delayTimes 延迟时间，单位：毫秒 ms
//     */
//    public void sendDelayMessageAfterCommit(String routeKey, Object message, final long delayTimes) {
//        transactionPostProcessor.afterCommit(() -> sendDelayMessage(routeKey, message, delayTimes));
//    }
//
//}
