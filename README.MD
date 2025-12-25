# 💳 Sistema de Pago en Java Swing

Una aplicación de escritorio desarrollada en Java usando Swing que permite simular pagos y reembolsos con distintos métodos de pago (Tarjeta de Crédito, PayPal y Transferencia Bancaria). La interfaz es moderna gracias a **FlatLaf**, mostrando información clara de comisiones y saldo disponible.

---

## 🚀 Características

- Selección de método de pago: **Tarjeta de Crédito**, **PayPal**, **Transferencia Bancaria**.
- Validación de saldo disponible antes de realizar el pago.
- Cálculo automático de **comisiones** según el método de pago:
    - PayPal: 2% de comisión sobre el monto.
    - Transferencia Bancaria: $5 fijos.
    - Tarjeta de Crédito: sin comisión.
- Interfaz moderna con **FlatLaf** (tipo IntelliJ).
- Visualización del saldo con formato de miles y signo monetario.
- Información detallada de cada pago y reembolso en el área de resultados.

---

## 🛠 Requisitos

- **Java JDK 17** o superior.
- **IntelliJ IDEA** o cualquier IDE compatible con Java.
- Librería **FlatLaf** (opcional para diseño moderno).

---

## ⚡ Instalación y ejecución

1. Clonar o descargar el proyecto.
2. Abrir el proyecto en **IntelliJ IDEA**.
3. Asegurarse de tener la librería FlatLaf en la carpeta `libs`:
libs/flatlaf-3.4.1.jar


4. Agregar FlatLaf al **classpath**.
5. Ejecutar la clase principal:

```java
GuiSwing.java
🎮 Uso
Seleccionar un método de pago en el ComboBox.

Ingresar el monto que se desea pagar o reembolsar.

Presionar el botón Pagar 💳 o Reembolsar 💰.

Revisar la información en el área de resultados:

Monto pagado o reembolsado.

Comisión aplicada (si corresponde).

Total con comisiones.

Saldo disponible actualizado.

💡 Ejemplo de pagos

| Método                  | Monto | Comisión | Total | Acción |
|-------------------------|-------|----------|-------|--------|
| PayPal                  | 1000  | 2%       | 1020  | Pago   |
| Transferencia Bancaria  | 500   | $5       | 505   | Pago   |
| Tarjeta de Crédito      | 200   | 0        | 200   | Pago   |

Si el saldo disponible es menor que el total con comisiones, 
el sistema muestra un mensaje de "Saldo insuficiente" 
y no permite realizar el pago.



📝 Notas
El sistema soporta comisiones automáticas para PayPal y 
Transferencia Bancaria.

La interfaz utiliza FlatLaf para bordes redondeados y diseño moderno.

Los valores monetarios están formateados con separador de miles ```

```
## Interfaz grafica
![Pantalla principal](img/sp.jpg)
