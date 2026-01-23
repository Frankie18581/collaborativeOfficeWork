package com.kwkj.collaborativeoffice.config;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.impl.history.HistoryLevel;
import org.camunda.bpm.engine.spring.SpringProcessEngineConfiguration;
import org.camunda.bpm.spring.boot.starter.property.CamundaBpmProperties;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import java.io.IOException;

/**
 * Camunda工作流引擎配置
 * 使用本地数据源和Spring事务管理器
 * 注意：Camunda工作流引擎不支持分布式事务，只能使用本地事务
 *
 * @author laigencheng
 * @since 2025-01-01
 */
@Slf4j
@Configuration
@ConditionalOnProperty(prefix = "camunda.bpm", name = "enabled", havingValue = "true", matchIfMissing = true)
public class CamundaConfig {

    /**
     * 配置Camunda ProcessEngine
     * 使用本地数据源和Spring事务管理器
     * 注意：Camunda不支持分布式事务，如果需要分布式事务功能，请考虑使用其他工作流引擎
     *
     * @param camundaBpmProperties Camunda配置属性
     * @param dataSource 本地数据源（非Seata代理数据源）
     * @param transactionManager Spring事务管理器
     * @return SpringProcessEngineConfiguration
     */
    @Bean
    public SpringProcessEngineConfiguration processEngineConfiguration(
            CamundaBpmProperties camundaBpmProperties,
            @Qualifier("dataSource") DataSource dataSource,
            PlatformTransactionManager transactionManager) {
        
        log.info("配置Camunda ProcessEngine，使用本地事务管理器（不支持分布式事务）");
        
        SpringProcessEngineConfiguration configuration = new SpringProcessEngineConfiguration();
        
        // 设置本地数据源（不使用Seata代理数据源）
        configuration.setDataSource(dataSource);
        
        // 设置事务管理器
        configuration.setTransactionManager(transactionManager);
        
        // 设置数据库名称和更新策略
        configuration.setDatabaseType(camundaBpmProperties.getDatabase().getType());
        configuration.setDatabaseSchemaUpdate(camundaBpmProperties.getDatabase().getSchemaUpdate());
        
        // 设置历史级别
        String historyLevelStr = camundaBpmProperties.getHistoryLevel();
        if ("FULL".equalsIgnoreCase(historyLevelStr)) {
            configuration.setHistoryLevel(HistoryLevel.HISTORY_LEVEL_FULL);
        } else if ("ACTIVITY".equalsIgnoreCase(historyLevelStr)) {
            configuration.setHistoryLevel(HistoryLevel.HISTORY_LEVEL_ACTIVITY);
        } else if ("AUDIT".equalsIgnoreCase(historyLevelStr)) {
            configuration.setHistoryLevel(HistoryLevel.HISTORY_LEVEL_AUDIT);
        } else if ("NONE".equalsIgnoreCase(historyLevelStr)) {
            configuration.setHistoryLevel(HistoryLevel.HISTORY_LEVEL_NONE);
        } else {
            configuration.setHistoryLevel(HistoryLevel.HISTORY_LEVEL_FULL); // 默认使用FULL
        }
        
        // 设置流程引擎名称
        configuration.setProcessEngineName(camundaBpmProperties.getProcessEngineName());
        
        // 启用作业执行
        configuration.setJobExecutorActivate(camundaBpmProperties.getJobExecution().isEnabled());
        
        // 设置部署资源
        ResourcePatternResolver resourcePatternResolver = new PathMatchingResourcePatternResolver();
        String[] deploymentPatterns = camundaBpmProperties.getDeploymentResourcePattern();
        if (deploymentPatterns != null && deploymentPatterns.length > 0) {
            try {
                java.util.List<Resource> resourceList = new java.util.ArrayList<>();
                for (String pattern : deploymentPatterns) {
                    Resource[] resources = resourcePatternResolver.getResources(pattern);
                    if (resources != null) {
                        resourceList.addAll(java.util.Arrays.asList(resources));
                    }
                }
                configuration.setDeploymentResources(resourceList.toArray(new Resource[0]));
                log.info("加载Camunda流程资源: {} 个文件", resourceList.size());
            } catch (IOException e) {
                log.error("加载Camunda流程资源失败", e);
                throw new RuntimeException("加载Camunda流程资源失败: " + e.getMessage(), e);
            }
        }
        
        // 启用ID生成器
        configuration.setIdGenerator(new org.camunda.bpm.engine.impl.persistence.StrongUuidGenerator());
        
        // 设置自动创建Schema
        configuration.setDatabaseSchemaUpdate("true");
        
        log.info("Camunda ProcessEngine配置完成，数据源类型: {}, 历史级别: {}", 
                configuration.getDatabaseType(), configuration.getHistoryLevel());
        
        return configuration;
    }
}