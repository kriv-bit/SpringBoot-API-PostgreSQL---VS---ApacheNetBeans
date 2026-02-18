package com.example.myfirstvsdbpry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class MyfirstvsdbpryApplication {

    @GetMapping("/")
    public String home() {
        return """
                <!DOCTYPE html>
                <html lang="es">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>Spring Boot + PostgreSQL en Visual Studio</title>
                    <style>
                        body {
                            margin: 0;
                            padding: 0;
                            font-family: Arial, Helvetica, sans-serif;
                            background: linear-gradient(135deg, #1e3c72, #2a5298);
                            color: white;
                            display: flex;
                            justify-content: center;
                            align-items: center;
                            height: 100vh;
                        }
                        .card {
                            background: rgba(255, 255, 255, 0.1);
                            padding: 40px;
                            border-radius: 15px;
                            box-shadow: 0 10px 25px rgba(0,0,0,0.4);
                            text-align: center;
                            backdrop-filter: blur(10px);
                        }
                        h1 {
                            margin-bottom: 10px;
                            font-size: 28px;
                        }
                        p {
                            margin: 5px 0;
                            font-size: 18px;
                        }
                        .footer {
                            margin-top: 20px;
                            font-size: 14px;
                            opacity: 0.8;
                        }
                    </style>
                </head>
                <body>
                    <div class="card">
                        <h1>>Spring Boot + PostgreSQL en Visual Studio</h1>
                        <p>Proyecto funcionando correctamente</p>
                        <p><strong>Estudiante::</strong> Kevin Orlando Rivera Lasso</p>
                        <p><strong>Código:</strong> 2222034022</p>
                        <div class="footer">
                            Servidor corriendo en puerto 8080
                        </div>
                    </div>
                </body>
                </html>
                """;
    }

    public static void main(String[] args) {
        SpringApplication.run(MyfirstvsdbpryApplication.class, args);
    }
}
