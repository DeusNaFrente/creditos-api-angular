🏦 Créditos API
API RESTful para consulta de créditos constituídos, com front-end em Angular(v21) e mensageria via Kafka.

🔧 Tecnologias Utilizadas
Back-end: Java 17, Spring Boot, Spring Data JPA, Hibernate
Front-end: Angular 17+
Banco de Dados: MySQL / MariaDB
Mensageria: Kafka + Zookeeper
Containerização: Docker / Docker Compose
Testes: JUnit 5 + Mockito

📡 Estrutura da API
1. Consultar por NFS-e
Endpoint:

http api/creditos/7891011

Parâmetro: numeroNfse (String)

Exemplo de retorno:

json

	{
		"id": 1,
		"numeroCredito": "123456",
		"numeroNfse": "7891011",
		"dataConstituicao": [
			2024,
			2,
			25
		],
		"valorIssqn": 1500.75,
		"tipoCredito": "ISSQN",
		"simplesNacional": true,
		"aliquota": 5.00,
		"valorFaturado": 30000.00,
		"valorDeducao": 5000.00,
		"baseCalculo": 25000.00
	},
	{
		"id": 2,
		"numeroCredito": "789012",
		"numeroNfse": "7891011",
		"dataConstituicao": [
			2024,
			2,
			26
		],
		"valorIssqn": 1200.50,
		"tipoCredito": "ISSQN",
		"simplesNacional": false,
		"aliquota": 4.50,
		"valorFaturado": 25000.00,
		"valorDeducao": 4000.00,
		"baseCalculo": 21000.00
	}


2. Consultar por número de crédito
Endpoint:

http api/creditos/credito/123456

Parâmetro: numeroCredito (String)

Exemplo de retorno:

json
	{
		"id": 1,
		"numeroCredito": "123456",
		"numeroNfse": "7891011",
		"dataConstituicao": [
			2024,
			2,
			25
		],
		"valorIssqn": 1500.75,
		"tipoCredito": "ISSQN",
		"simplesNacional": true,
		"aliquota": 5.00,
		"valorFaturado": 30000.00,
		"valorDeducao": 5000.00,
		"baseCalculo": 25000.00
	}


🗃️ Banco de Dados - Mysql
Tabela credito - Usando o Workbench
Criação:

CREATE TABLE credito (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    numero_credito	VARCHAR(50)	NOT NULL,
    numero_nfse   	VARCHAR(50)	NOT NULL,
    data_constituicao DATE NOT NULL,
    valor_issqn DECIMAL(15, 2) NOT NULL,
    tipo_credito  	VARCHAR(50)	NOT NULL,
    simples_nacional  BOOLEAN NOT NULL,
    aliquota      	DECIMAL(5, 2)  NOT NULL,
    valor_faturado	DECIMAL(15, 2) NOT NULL,
	valor_deducao 	DECIMAL(15, 2) NOT NULL,
	base_calculo  	DECIMAL(15, 2) NOT NULL
);

População:
INSERT INTO credito (numero_credito, numero_nfse, data_constituicao, valor_issqn, tipo_credito, simples_nacional, aliquota, valor_faturado, valor_deducao, base_calculo)
VALUES
('123456', '7891011', '2024-02-25', 1500.75, 'ISSQN', true, 5.0, 30000.00, 5000.00, 25000.00),
('789012', '7891011', '2024-02-26', 1200.50, 'ISSQN', false, 4.5, 25000.00, 4000.00, 21000.00),
('654321', '1122334', '2024-01-15', 800.50, 'Outros', true, 3.5, 20000.00, 3000.00, 17000.00);


🐳 Rodando o projeto com Docker
Build e start
Dentro da pasta de projeto:
\creditos-api
docker compose up --build

Containers incluídos
creditos-api: Spring Boot API
creditos-api-kafka-1: Kafka broker
creditos-api-zookeeper-1: Zookeeper


💻 Front-end Angular
Serviço principal: CreditoService
Componente principal: AppComponent
Funcionalidades
Busca por NFS-e ou número de crédito
Tabela de resultados
Mensagem de erro quando não encontra
Rodar front-end
Na pasta do front: 
\angular\creditos-frontend
ng serve
Acesse: http://localhost:4200

🧪 Testes
Testes unitários com JUnit 5 + Mockito para o Controller
Rodar testes:
Dentro da pasta de teste:
creditos-api\src\test\java\com\jr\creditos
mvn test

📝 Observações
Kafka envia eventos a cada consulta realizada (mensageria extra)
CORS configurado para Angular local (localhost:4200)
Banco de dados remoto configurado no .env ou application.properties
