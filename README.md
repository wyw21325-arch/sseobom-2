# 써봄 (sseobom) — TOPIK 54 Essay Study (Gradle, Spring Boot 4.1.1, Java 25)

Run: open this folder in IntelliJ (Open as Gradle project), run `SseobomApplication`.

- Web:  http://localhost:8083/essays
- H2:   http://localhost:8083/h2-console  (JDBC URL: jdbc:h2:mem:sseobomdb)
- API:  see requests.http

TOPIK II Q54 practice: save the question + your essay, and the page counts characters
(spaces count, line breaks don't) and shows a green badge when it is 600~700.
🔊 buttons read the essay / words with the browser Korean voice (TTS).
Sample essays in data.sql are original practice essays.
Bulk words: one per line, `간과하다 = လျစ်လျူရှုသည်`.
