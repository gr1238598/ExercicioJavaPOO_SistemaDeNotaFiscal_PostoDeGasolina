# 🧾 Sistema de Nota Fiscal - Posto de Gasolina

Este projeto simula o cálculo e emissão de notas fiscais para um posto de gasolina. Ele lida com a venda de combustíveis e serviços, considerando impostos e descontos.

## ✅ Funcionalidades

* Cálculo de valor bruto
* Cálculo de desconto para clientes fidelidade (5%)
* Cálculo de impostos:

  * Gasolina: 30%
  * Etanol: 20%
  * Diesel: 12%
  * Serviços (ISS): 5%
* Cálculo do valor total final
* Geração de nota fiscal com descrição, quantidade, preço, desconto, imposto e total

## 🧱 Estrutura

* **Interface `Calculavel`**: define os métodos obrigatórios para produtos e serviços
* **Classe Abstrata `Produto`**: base para gasolina, etanol e diesel
* **Classe `Servico`**: representa serviços como troca de óleo, alinhamento, etc.
* **Classes `Gasolina`, `Etanol`, `Diesel`**: implementam impostos específicos
* **Classe `Programa`**: executa o sistema e mostra o resultado


