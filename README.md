# Grails EHCache example

Grails application showing how to use [EHCache](https://www.ehcache.org/) as a [Grails](https://grails.apache.org/) Cache

* [Grails](https://grails.apache.org/) 6.2.3
* [Grails EHCache plugin](https://github.com/grails-plugins/grails-cache-ehcache) 3.0.0
* [EHCache](https://www.ehcache.org/) 3.10.8

Create an application

    grails create-app grails-ehcache-example

Then add the Grails Cache plugin and the EHCache plugin to the dependencies list in `build.gradle`

    dependencies {
        ...
        implementation 'org.grails.plugins:cache'
        implementation 'org.grails.plugins:cache-ehcache:3.0.0'
        ...
}

Create controller, services etc. for the application.

This example has a simple [Example](grails-app/controllers/grails/ehcache/example/ExampleController.groovy) controller
exposing two endpoints and a simple [Example](grails-app/services/grails/ehcache/example/ExampleService.groovy) service
with a method to show the cached value and an endpoint to flush the cache data.

The cache can be configured by adding an [ehcache.xml](grails-app/conf/ehcache.xml) file.
In this example I have set the TTL to 2 minutes.

Query the data, which will then be cached for 2 minutes

    curl http://localhost:8080/example

Flush the data (instead of waiting for the cache to timeout after the configured 2 minutes)

    curl http://localhost:8080/example/flush
