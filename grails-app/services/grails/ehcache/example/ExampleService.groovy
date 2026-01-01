package grails.ehcache.example

import grails.gorm.transactions.Transactional
import grails.plugin.cache.CacheEvict
import grails.plugin.cache.Cacheable

import java.time.LocalDateTime

@Transactional
class ExampleService {

    @Cacheable('messages')
    LocalDateTime serviceMethod() {
        return LocalDateTime.now()
    }

    @CacheEvict(value="messages", allEntries = true)
    String flush() {
        return 'OK'
    }

}
