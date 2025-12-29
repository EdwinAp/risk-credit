#!/bin/bash

# Case 1: COMP-001 con FINANCIAL_LEASE, solicitud dentro del umbral de ventas, historial excelente
curl -X POST http://localhost:8080/api/risk/evaluate \
  -H "Content-Type: application/json" \
  -d '{"companyId":"COMP-001","requestedAmount":300000,"financialProduct":"FINANCIAL_LEASE","incorporationDate":"2023-01-01"}'

# Case 2: COMP-001 con OPERATING_LINE, solicitud muy alta (>8x ventas)
curl -X POST http://localhost:8080/api/risk/evaluate \
  -H "Content-Type: application/json" \
  -d '{"companyId":"COMP-001","requestedAmount":500000,"financialProduct":"OPERATING_LINE","incorporationDate":"2022-01-01"}'

# Case 3: COMP-001 nueva empresa (<18 meses) con FINANCIAL_LEASE
curl -X POST http://localhost:8080/api/risk/evaluate \
  -H "Content-Type: application/json" \
  -d '{"companyId":"COMP-001","requestedAmount":100000,"financialProduct":"FINANCIAL_LEASE","incorporationDate":"2025-01-01"}'

# Case 4: COMP-999 con deuda vencida >90 días, producto REVOLVING_CREDIT
curl -X POST http://localhost:8080/api/risk/evaluate \
  -H "Content-Type: application/json" \
  -d '{"companyId":"COMP-999","requestedAmount":100000,"financialProduct":"REVOLVING_CREDIT","incorporationDate":"2020-01-01"}'

# Case 5: COMP-777 con juicio mercantil abierto, producto OPERATING_LINE
curl -X POST http://localhost:8080/api/risk/evaluate \
  -H "Content-Type: application/json" \
  -d '{"companyId":"COMP-777","requestedAmount":150000,"financialProduct":"OPERATING_LINE","incorporationDate":"2021-01-01"}'

# Case A: COMP-001 solicitud pequeña, historial excelente, producto OPERATING_LINE
curl -X POST http://localhost:8080/api/risk/evaluate \
  -H "Content-Type: application/json" \
  -d '{"companyId":"COMP-001","requestedAmount":20000,"financialProduct":"OPERATING_LINE","incorporationDate":"2020-01-01"}'

# Case B: COMP-002 sin historial excelente, ventas no disponibles, producto REVOLVING_CREDIT
curl -X POST http://localhost:8080/api/risk/evaluate \
  -H "Content-Type: application/json" \
  -d '{"companyId":"COMP-002","requestedAmount":100000,"financialProduct":"REVOLVING_CREDIT","incorporationDate":"2022-01-01"}'

# Case C: COMP-001 nueva empresa (<18 meses) con solicitud muy alta, producto OPERATING_LINE
curl -X POST http://localhost:8080/api/risk/evaluate \
  -H "Content-Type: application/json" \
  -d '{"companyId":"COMP-001","requestedAmount":600000,"financialProduct":"OPERATING_LINE","incorporationDate":"2025-01-01"}'

# Case D: COMP-002 sin historial excelente, producto FINANCIAL_LEASE
curl -X POST http://localhost:8080/api/risk/evaluate \
  -H "Content-Type: application/json" \
  -d '{"companyId":"COMP-002","requestedAmount":100000,"financialProduct":"FINANCIAL_LEASE","incorporationDate":"2022-01-01"}'

# Case E: COMP-777 con juicio mercantil y producto FINANCIAL_LEASE
curl -X POST http://localhost:8080/api/risk/evaluate \
  -H "Content-Type: application/json" \
  -d '{"companyId":"COMP-777","requestedAmount":200000,"financialProduct":"FINANCIAL_LEASE","incorporationDate":"2022-01-01"}'
