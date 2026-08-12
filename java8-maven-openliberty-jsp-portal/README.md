# Java 8 + Maven + Open Liberty + JSP 2.3 Portal

Training project with 15 JSP pages, Java 8, Maven, Open Liberty, Servlet 4.0, JSTL 1.2 and the `javax.*` namespace.

## Run

Prerequisites: JDK 8 and Maven.

```powershell
java -version
mvn -version
mvn clean package
mvn liberty:dev
```

Open:

`http://localhost:9080/java8-maven-openliberty-jsp-portal/`

Stop with Ctrl+C or:

```powershell
mvn liberty:stop
```

## Pages

login.jsp, index.jsp, home.jsp, employees.jsp, employee-details.jsp, departments.jsp, projects.jsp, project-details.jsp, reports.jsp, profile.jsp, settings.jsp, help.jsp, about.jsp, contact.jsp, notifications.jsp.

Reusable fragments: `includes/header.jspf` and `includes/footer.jspf`.

## Migration baseline

Java 8 -> Java 21
Java EE 8 -> newer Jakarta EE
JSP 2.3 -> newer Jakarta Server Pages
Servlet 4.0 -> newer Jakarta Servlet
`javax.*` -> `jakarta.*`

The Liberty configuration intentionally uses the explicit `jsp-2.3` feature.
