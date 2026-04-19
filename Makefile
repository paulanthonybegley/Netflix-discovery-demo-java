.PHONY: help build run test clean stop

help:
	@echo "Netflix Discovery - Make Commands"
	@echo "================================"
	@echo "make build    - Compile the project"
	@echo "make run     - Run the application"
	@echo "make test   - Run tests"
	@echo "make clean  - Clean build artifacts"
	@echo "make stop   - Stop running server"

build:
	mvn clean compile

run:
	mvn spring-boot:run

test:
	mvn test

clean:
	rm -f netflix.db
	mvn clean