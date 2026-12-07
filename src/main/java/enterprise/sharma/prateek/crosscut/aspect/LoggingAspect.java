package enterprise.sharma.prateek.crosscut.aspect;

import java.util.Arrays;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class LoggingAspect {

	private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

	private static final String POINTCUT = "@annotation(enterprise.sharma.prateek.crosscut.annotation.Loggable)";

	// Executes before the target method
	@Before(POINTCUT)
	public void logMethodEntry(JoinPoint joinPoint) {

		log.info("ENTERING METHOD: {}.{} | Arguments: {}", joinPoint.getSignature().getDeclaringTypeName(),
				joinPoint.getSignature().getName(), Arrays.deepToString(joinPoint.getArgs()));
	}

	// Executes after the target method, regardless of outcome
	@After(POINTCUT)
	public void logMethodExit(JoinPoint joinPoint) {

		log.info("EXITING METHOD: {}", joinPoint.getSignature().toShortString());
	}

	// Executes only when the target method returns successfully
	@AfterReturning(pointcut = POINTCUT, returning = "result")
	public void logMethodReturn(JoinPoint joinPoint, Object result) {

		log.info("METHOD RETURNED: {} | Return Value: {}", joinPoint.getSignature().toShortString(), result);
	}

	// Executes when the target method throws an exception
	@AfterThrowing(pointcut = POINTCUT, throwing = "exception")
	public void logMethodException(JoinPoint joinPoint, Throwable exception) {

		log.error("METHOD FAILED: {} | Exception: {}", joinPoint.getSignature().toShortString(), exception.getMessage(),
				exception);
	}

}
