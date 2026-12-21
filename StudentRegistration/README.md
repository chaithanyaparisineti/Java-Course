# StudentRegistration

Spring MVC student registration demo (in-memory form submission; no database configured).

## Supported runtime
- JDK 17 or 21
- Maven 3.8+
- Apache Tomcat 10.1.x (Jakarta Servlet 6.0)

Do not deploy this Jakarta/Spring 6 project on Tomcat 9 or older.

## Build
Run `mvn clean package` from this folder. The WAR is `target/StudentRegistration.war`.

## Eclipse
1. Import > Maven > Existing Maven Projects; select this folder.
2. Set project JRE to JDK 17 or 21.
3. Maven > Update Project (check Force Update).
4. Add/configure Apache Tomcat 10.1 and select this project under Add and Remove.
5. Project > Clean, then Run As > Run on Server.

## URLs
With context root `StudentRegistration`:
- `http://localhost:8080/StudentRegistration/`
- `http://localhost:8080/StudentRegistration/register`

The form submits to `/register` using the application's context path. The application displays the submitted values; it does not persist them.
