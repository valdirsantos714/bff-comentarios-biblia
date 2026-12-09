package com.valdirsantos714.bff.comentarios.feign.config;

import feign.Logger;
import feign.Request;
import feign.RetryableException;
import feign.Retryer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

@Configuration
public class FeignConfig {

    @Bean
    public Logger.Level feignLoggerLevel() {
        return Logger.Level.FULL;
    }

    @Bean
    public Request.Options feignRequestOptions(
            @Value("${feign.client.config.default.connect-timeout:5000}") int connectTimeout,
            @Value("${feign.client.config.default.read-timeout:10000}") int readTimeout
    ) {
        return new Request.Options(connectTimeout, TimeUnit.MILLISECONDS, readTimeout,
                TimeUnit.MILLISECONDS, true);
    }

    @Bean
    public Retryer feignRetryer(
            @Value("${feign.retry.period:500}") long period,
            @Value("${feign.retry.max-period:2000}") long maxPeriod,
            @Value("${feign.retry.max-attempts:3}") int maxAttempts
    ) {
        return new Retryer.Default(period, maxPeriod, maxAttempts) {
            @Override
            public void continueOrPropagate(RetryableException exception) {
                int status = exception.status();
                boolean retryableStatus = status >= 500 && status <= 599;
                boolean retryableTimeout = status == -1;

                if (!retryableStatus && !retryableTimeout) {
                    throw exception;
                }

                super.continueOrPropagate(exception);
            }

            @Override
            public Retryer clone() {
                return new Retryer.Default(period, maxPeriod, maxAttempts) {
                    @Override
                    public void continueOrPropagate(RetryableException exception) {
                        int status = exception.status();
                        boolean retryableStatus = status >= 500 && status <= 599;
                        boolean retryableTimeout = status == -1;

                        if (!retryableStatus && !retryableTimeout) {
                            throw exception;
                        }

                        super.continueOrPropagate(exception);
                    }

                    @Override
                    public Retryer clone() {
                        return this;
                    }
                };
            }
        };
    }
}
