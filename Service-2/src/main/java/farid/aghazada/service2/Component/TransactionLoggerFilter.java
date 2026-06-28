package farid.aghazada.service2.Component;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class TransactionLoggerFilter implements Filter {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) {
        HttpServletRequest httpRequest = (HttpServletRequest) req;
        HttpServletResponse httpResponse = (HttpServletResponse) res;

        String transactionId = httpRequest.getHeader("X-Transaction-Id");
        if (transactionId == null || transactionId.isBlank()) {
            transactionId = UUID.randomUUID().toString();
        }

        MDC.put("transactionId", transactionId);

        logger.info("[{}] [TRANSACTION] Request: {} {}",
                transactionId, httpRequest.getMethod(), httpRequest.getRequestURI());

        try {
            chain.doFilter(req, res);
            logger.info("[{}] [TRANSACTION] Response: {}",
                    transactionId, httpResponse.getStatus());
        } catch (Exception e) {
            logger.error("[{}] [TRANSACTION] Response: ERROR - {}",
                    transactionId, e.getMessage());
            throw new RuntimeException(e);
        } finally {
            MDC.clear();
        }
    }
}
