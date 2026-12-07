# Prosthetic Resolution Helper

**EN** — Open source assistant that suggests prosthetic/impression components for Straumann implants.
A local model (Ollama + Qwen) only turns the user's sentence into structured fields; **code and a catalog decide the answer**.
Suggestions are not conclusive: the final choice is the professional's responsibility. Not affiliated with Straumann; the sample catalog contains fake data.

**PT** — Assistente open source que sugere componentes protéticos e de moldagem para implantes Straumann.
O modelo local (Ollama + Qwen) só transforma a frase em campos estruturados; **o código e o catálogo decidem a resposta**.
As sugestões não são conclusivas: a escolha final é responsabilidade do profissional. Sem vínculo com a Straumann; o catálogo de exemplo tem dados fictícios.

## Flow / Fluxo
question → model extracts JSON → Java validates → catalog lookup → answer (or fixed fallback)

## Run / Rodar
```bash
ollama pull qwen2.5:1.5b        # or the model you already have (ollama list)
# edit prh.ollama.model in src/main/resources/application.yml if needed
mvn spring-boot:run
```
```bash
curl -X POST localhost:8080/api/chat -H "Content-Type: application/json" \
  -d '{"message":"Bone level implant 3.3, 2mm of gingiva, screw-retained prosthesis"}'
```
Tests: `mvn test`

## Architecture / Arquitetura (hexagonal)
- `domain` — models and ports (no framework)
- `application` — use case (`SuggestComponentsService`)
- `adapter.in.web` — REST controller + rate limit
- `adapter.out.llm` — Ollama adapter (swap the model/provider here)
- `adapter.out.catalog` — in-memory catalog (swap for a database adapter here)
