package cn.com.pinai.service.event;

import cn.com.pinai.core.transaction.TransactionPostProcessor;
import com.google.common.eventbus.EventBus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class EventProducer {

    @Autowired
    private EventHub eventHub;
    @Autowired
    private TransactionPostProcessor postProcessor;

    public <T> void post(String identifier, T data) {
        EventBus eventBus = eventHub.getEventBus(identifier);
        if (eventBus == null) {
            log.error("identifier [ {} ] 没有事件监听者", identifier);
            return;
        }
        eventBus.post(data);
    }

    public <T> void postAfterComplete(String identifier, T data) {
        postProcessor.afterComplete(() -> this.post(identifier, data));
    }

}
