# API sob ataque DDoS - Demo

Projeto simples para exercicio de monitoramento e protecao.

## Endpoints

- GET `/api/status`
- GET `/api/dados`
- POST `/api/processar`
- GET `/api/monitoramento`

## O que foi implementado

- Contador total de requisicoes
- Contador por endpoint
- Contador por IP
- Rate limit por IP com resposta HTTP 429
- Simulador de carga em Java no arquivo `src/main/java/Main.java`

## Como rodar

```powershell
cd "C:\Users\20231148060001\Documents\atividade teste de software\demo"
.\mvnw.cmd spring-boot:run
```

Em outro terminal, rode o simulador:

```powershell
Abra o arquivo src/main/java/Main.java e clique em Run na IDE
```

## Como responder a analise

- Total de requisicoes: ver `totalRequisicoes` em `/api/monitoramento`
- Endpoint mais afetado: maior valor em `porEndpoint`
- Houve gargalos: observar aumento de 429, erros e tempo de resposta

## Medidas de seguranca sugeridas

- Rate limiting e throttling
- API Gateway
- Cache
- Load balancer
- WAF
- CDN
- Bloqueio de IP suspeito


# AtividadeAPIataquesDDoS
