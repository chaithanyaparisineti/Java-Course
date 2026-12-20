# ProductApp — Spring MVC Product Registration

This is a Maven WAR project using Spring MVC, JSP, Jakarta Servlet 6.0 and Java 17.

## Fixed issues
- Added `WEB-INF/web.xml` to register Spring's `DispatcherServlet` and map requests.
- Put the Spring MVC configuration at `/WEB-INF/spring-servlet.xml`, matching `web.xml`.
- Moved JSP views into `/WEB-INF/views/`, matching the configured view resolver.
- Added a welcome page that redirects the application root to `/product`.
- Aligned the project compiler and Eclipse Java level with Java 17 (supported by Tomcat 10.1).

## Requirements
- JDK 17 or newer
- Eclipse IDE for Enterprise Java and Web Developers
- Apache Tomcat 10.1.x
- Maven 3.8+

## Run in Eclipse
1. Extract this ZIP.
2. In Eclipse choose **File → Import → Maven → Existing Maven Projects**.
3. Select the extracted `ProductApp` folder and finish the import.
4. Right-click the project → **Maven → Update Project**.
5. Configure a JDK 17 installation in **Window → Preferences → Java → Installed JREs**.
6. Add Apache Tomcat 10.1 in the **Servers** view. Ensure the server runtime uses JDK 17 or newer.
7. Right-click the project → **Run As → Run on Server** and select Tomcat 10.1.
8. Open `http://localhost:8080/ProductApp/` (or your configured Tomcat port/context path).

The application should redirect to the Product Registration form. Submit a product to see the result page.

## Build from a terminal
From this folder run:

```bash
mvn clean package
```

Deploy `target/ProductApp.war` to Tomcat 10.1's `webapps` folder, start Tomcat, and open `http://localhost:8080/ProductApp/`.

## Important
This is a Jakarta-based Spring 6 application. Use Tomcat 10.1, not Tomcat 9, because Tomcat 9 uses the older `javax.servlet` namespace.
