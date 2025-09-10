package com.monitor.dynamicscheduler.task;

import com.monitor.dynamicscheduler.model.ScheduledTask;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

import java.util.concurrent.*;

/**
 * @author Yao.mou
 * @Description
 * @create 2025-09-08 14:41
 */
@Component
public class TaskRunner {
    private final ScheduledExecutorService scheduler;
    private final ConcurrentMap<String, ScheduledFuture<?>> futures = new ConcurrentHashMap<>();
    public TaskRunner(ScheduledExecutorService scheduler) {
        this.scheduler = scheduler;
    }

    public void scheduleTask(ScheduledTask task) {
        ScheduledFuture<?> future = scheduler.scheduleWithFixedDelay(
                () -> executeTask(task),
                task.getFixedDelayMillis(),
                task.getFixedDelayMillis(),
                TimeUnit.MILLISECONDS
        );
        futures.put(task.getTaskId(), future);
    }

    private void executeTask(ScheduledTask task) {
        try {
            task.execute();
        } catch (Exception e) {
            task.onFailure(e);
            cancelTask(task.getTaskId());
        }
    }

    public void cancelTask(String taskId) {
        ScheduledFuture<?> future = futures.remove(taskId);
        if (future != null) {
            future.cancel(false);
        }
    }

    @PreDestroy
    public void cleanup() {
        futures.values().forEach(future -> future.cancel(false));
        scheduler.shutdownNow();
    }
}

