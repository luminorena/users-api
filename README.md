<h1>Репозиторий с примерами кода для конференции QA-sisters conf #4</h1>

* Основной код в блоке main представляет собой приложение на Java Spring Boot.
* В блоке тестов в test находятся юнит-тесты на Java код, примеры с использованием 
  TestContainers + Docker.
* Также в блоке тестов в package fuzzing находятся примеры фаззинга. 
  Чтобы сделать запуск фазера, надо установить переменную окружения JAZZER_FUZZ=1 для теста через
  Edit configurations

<strong style="color: #856404;">&#x26A0; Внимание!</strong><br>

Для запуска юнит тестов необходимо запустить предварительно Docker, а также
иметь предустановленную PostgreSQL. 
Приложение требует БД, а тесты запускаются в докере.

* Swagger можно найти по ссылке 

<pre><code>
http://localhost:8080/swagger-ui/index.html
<br>
<img src="img/img.png" alt="Swagger">
</code></pre>






