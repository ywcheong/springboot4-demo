# Spring Boot 4.0 Demo

[Spring Boot 4.0](https://github.com/spring-projects/spring-boot/releases/tag/v4.0.0)이 [Spring Framework 7.0.1](https://github.com/spring-projects/spring-framework/releases/tag/v7.0.1)과 함께 나왔습니다! [주요 변경점은 이 링크를 참고하세요](https://spring.io/blog/2025/09/02/road_to_ga_introduction). 이 프로젝트는 초간단 Spring Boot 4.0 테크데모 테스트입니다. 이 프로젝트의 스펙은 다음과 같습니다.

- 언어: Kotlin
- 런타임: JDK 25
	- **단, 빌드 환경은 JDK 24**
- 라이브러리
	- Spring Boot 4.0
	- Spring 7.0.1
	- H2DB, JPA 의존성 포함

아직 Kotlin이 JDK 25 빌드를 지원하지 않기 때문에 JDK 24 환경에서 빌드한 코드를 JDK 25 JVM에서 실행하는 대안을 택했습니다. 이로 인해 다음 설정을 `build.gradle`에 추가했습니다.

```groovy
java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

tasks.withType(JavaCompile).configureEach {
    options.release = 24
}

tasks.withType(KotlinCompile).configureEach {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_24
    }
}
```