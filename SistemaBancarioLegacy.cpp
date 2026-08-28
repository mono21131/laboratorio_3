// SistemaBancarioLegacy.cpp - Código original auditado

#include <iostream>
#include <fstream>
#include <string>
// OBSERVACIÓN: Se requiere incluir <cstring> obligatoriamente; de lo contrario, 
// compiladores estándar emiten un error al no encontrar la definición de la función 'strcpy'.

struct CuentaLegacy {
    // HALLAZGO DE DISEÑO: Los campos son públicos por omisión, lo que rompe 
    // el encapsulamiento y permite alterar el saldo directamente sin validaciones.

    char* titular;
    double saldo;
    int tipoCuenta; // 1: Ahorros, 2: Corriente
    
    // HALLAZGO DE ARQUITECTURA: El uso de selectores numéricos para tipos de cuenta 
    // fuerza el uso de bifurcaciones condicionales, vulnerando el Principio Abierto/Cerrado (OCP).

    double limiteSobregiro;
};

CuentaLegacy* crearCuenta(const char* nombre, double saldoInicial, int tipo) {
    // VULNERABILIDAD DE MEMORIA (Memory Leak - Estructura): Se reserva memoria 
    // dinámica en el Heap con 'new', la cual nunca se libera mediante 'delete'.
    CuentaLegacy* c = new CuentaLegacy();

    // VULNERABILIDAD DE MEMORIA (Memory Leak - Cadena): Se asignan 50 bytes 
    // en el Heap para el titular sin un destructor asociado, generando un bloqueo permanente en RAM.
    c->titular = new char[50];

    // DEFICIENCIA DE SEGURIDAD (Buffer Overflow): 'strcpy' carece de validación de límites. 
    // Copiar cadenas mayores a 49 caracteres corrompe regiones adyacentes de memoria.
    strcpy(c->titular, nombre);

    c->saldo = saldoInicial;
    c->tipoCuenta = tipo;
    c->limiteSobregiro = (tipo == 2) ? 500.0 : 0.0;
    return c;
}

void procesarRetiro(CuentaLegacy* c, double monto) {
    // DEFICIENCIA DE CONCURRENCIA: Ausencia de sincronización (Thread-Safety). 
    // Ejecuciones paralelas concurrentes provocan condiciones de carrera sobre el saldo.

    if (c->tipoCuenta == 1 && c->saldo >= monto) {
        c->saldo -= monto;
    } else if (c->tipoCuenta == 2 && (c->saldo + c->limiteSobregiro) >= monto) {
        c->saldo -= monto; // Transacción ejecutada sin registro en bitácoras de auditoría.
    }
    
    // DEFICIENCIA OPERATIVA: Al retornar 'void', las operaciones rechazadas 
    // por fondos insuficientes no notifican excepciones ni generan trazas informativas.

    // ADVERTENCIA DE CICLO DE VIDA: La falta de liberación de memoria (*titular* y *c*) 
    // genera degradación progresiva de recursos en escenarios de alta concurrencia.
}
