package toy.ttodo

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class TTodoApplication

fun main(args: Array<String>) {
    runApplication<TTodoApplication>(*args)
}