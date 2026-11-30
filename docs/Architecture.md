# Architecture

GiftWise uses a Java MVC web application with a browser, a Tomcat application server and MySQL. JSP pages act as views, Servlets receive requests, Java classes hold the models and recommendation logic, and DAO classes perform JDBC operations. Keeping SQL and matching rules out of JSP pages makes the system easier to test and maintain. The same recommendation service supports the HTML page and the REST endpoint. This changes the original proposal's mobile client into a responsive browser client while preserving its client/server/database separation.

See Architecture.png and ER_Diagram.png. The diagram is a logical architecture, not a network deployment drawing.
