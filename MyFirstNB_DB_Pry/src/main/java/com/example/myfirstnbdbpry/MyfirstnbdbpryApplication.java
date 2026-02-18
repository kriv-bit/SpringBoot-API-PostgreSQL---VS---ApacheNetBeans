package com.example.myfirstnbdbpry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@SpringBootApplication
public class MyfirstnbdbpryApplication {

    @GetMapping("/")
    public String home() {
        return """
                <!DOCTYPE html>
                <html lang="es">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>Spring Boot + PostgreSQL - NetBeans</title>
                    <style>
                        body {
                            margin: 0;
                            padding: 0;
                            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
                            background: linear-gradient(135deg, #ff6f00, #1e88e5);
                            color: white;
                            display: flex;
                            justify-content: center;
                            align-items: center;
                            height: 100vh;
                        }
                        .card {
                            background: rgba(0, 0, 0, 0.4);
                            padding: 45px;
                            border-radius: 20px;
                            box-shadow: 0 15px 30px rgba(0,0,0,0.5);
                            text-align: center;
                            width: 400px;
                        }
                        h1 {
                            font-size: 30px;
                            margin-bottom: 15px;
                            color: #ffd54f;
                        }
                        p {
                            font-size: 18px;
                            margin: 8px 0;
                        }
                        .badge {
                            margin-top: 20px;
                            padding: 10px 20px;
                            background: #1565c0;
                            border-radius: 25px;
                            display: inline-block;
                            font-weight: bold;
                        }
                        .footer {
                            margin-top: 25px;
                            font-size: 14px;
                            opacity: 0.8;
                        }
                    </style>
                </head>
                <body>
                    <div class="card">
                        <h1>Spring Boot + PostgreSQL en NetBeans</h1>
                        <p>Proyecto funcionando correctamente</p>
                        <p><strong>Autor:</strong> Kevin Orlando Rivera Lasso</p>
                        <p><strong>Código:</strong> 2222034022</p>
                        <div class="badge">Servidor activo en puerto 8080</div>
                        <div class="footer">
                            Proyecto desarrollado en Apache NetBeans
                        </div>
                    </div>
                </body>
                </html>
                """;
    }

    public static void main(String[] args) {
        SpringApplication.run(MyfirstnbdbpryApplication.class, args);
    }
}
