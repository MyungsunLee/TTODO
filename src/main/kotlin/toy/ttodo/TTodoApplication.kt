package toy.ttodo

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.data.jpa.repository.config.EnableJpaAuditing

@SpringBootApplication
@EnableJpaAuditing
class TTodoApplication

fun main(args: Array<String>) {
    runApplication<TTodoApplication>(*args)
}