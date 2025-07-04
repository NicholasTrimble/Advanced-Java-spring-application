package edu.wgu.d387_sample_code.config;

import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@EnableJpaRepositories("edu.wgu.d387_sample_code.repository")
@EnableTransactionManagement
public class DatabaseConfig {

}
