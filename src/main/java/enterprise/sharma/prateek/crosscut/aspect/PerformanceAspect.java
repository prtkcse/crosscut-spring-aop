package enterprise.sharma.prateek.crosscut.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;

@Aspect
@Component
@Order(2)
public class PerformanceAspect {

	private static final Logger log = LoggerFactory.getLogger(PerformanceAspect.class);

	private final MeterRegistry meterRegistry;

	@Value("${app.aop.performance.slow-call-threshold-ms}")
	private long slowCallThresholdMs;

	public PerformanceAspect(MeterRegistry meterRegistry) {
		this.meterRegistry = meterRegistry;
	}

	@Around("@annotation(enterprise.sharma.prateek.crosscut.annotation.TrackPerformance)")
	public Object monitorPerformance(ProceedingJoinPoint joinPoint) throws Throwable {

		String className = joinPoint.getTarget().getClass().getSimpleName();

		String methodName = joinPoint.getSignature().getName();

		Timer.Sample sample = Timer.start(meterRegistry);

		try {

			// Execute the actual business method
			return joinPoint.proceed();

		} finally {

			// Record execution duration
			Timer timer = Timer.builder("app.method.execution").description("Business method execution time")
					.tag("class", className).tag("method", methodName).register(meterRegistry);

			long executionTimeNanos = sample.stop(timer);

			long executionTimeMs = executionTimeNanos / 1_000_000;

			log.info("PERFORMANCE: {}.{} executed in {} ms", className, methodName, executionTimeMs);

			// Detect slow method execution
			if (executionTimeMs > slowCallThresholdMs) {

				log.warn("SLOW METHOD ALERT: {}.{} took {} ms. Threshold: {} ms", className, methodName,
						executionTimeMs, slowCallThresholdMs);

				Counter.builder("app.method.slow.calls").description("Number of slow business method executions")
						.tag("class", className).tag("method", methodName).register(meterRegistry).increment();
			}
		}
	}

}
