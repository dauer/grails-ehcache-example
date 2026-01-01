package grails.ehcache.example

import java.time.format.DateTimeFormatter

class ExampleController {

    ExampleService exampleService

    def index() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
        render exampleService.serviceMethod().format(formatter)
    }

    def flush() {
        render exampleService.flush()
    }

}
