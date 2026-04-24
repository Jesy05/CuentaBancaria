package main;

import models.CuentaBancaria;

import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        String lecturaInicial = JOptionPane.showInputDialog("¡Bienvenido a su aplicación bancaria! \n                        ── ⋆⋅☆⋅⋆ ── \n Ingrese el saldo inicial de su cuenta: \n");
        double saldoInicial = Double.parseDouble(lecturaInicial); //porque en cosas de dinero es mejor algo más flexible q entreros

        CuentaBancaria cuenta = new CuentaBancaria(saldoInicial);
        boolean continuar = true;

        while (continuar) {
            String menu = "--- ˚✩‧₊ MENÚ BANCARIO⋆✩‧₊˚ ---\n" + //profe, descubrí que puedo decorar con símbolos :)
                    "1. Depositar\n" +
                    "2. Retirar\n" +
                    "3. Consultar Saldo\n" +
                    "4. Salir\n" +
                    "Seleccione una opción:";

            String opcionStr = JOptionPane.showInputDialog(menu);

            if (opcionStr == null || opcionStr.equals("4")) {
                continuar = false;
                continue;
            }

            switch (opcionStr) {
                case "1":
                    String dep = JOptionPane.showInputDialog("Monto a depositar:");
                    cuenta.depositar(Double.parseDouble(dep));
                    JOptionPane.showMessageDialog(null, "Depósito procesado.");
                    break;

                case "2":
                    String ret = JOptionPane.showInputDialog("Monto a retirar:");
                    double montoRetiro = Double.parseDouble(ret);
                    if (montoRetiro > cuenta.consultarSaldo()) {
                        JOptionPane.showMessageDialog(null, "Fondos insuficientes.");
                    } else {
                        cuenta.retirar(montoRetiro);
                        JOptionPane.showMessageDialog(null, "Retiro procesado.");
                    }
                    break;

                case "3":
                    JOptionPane.showMessageDialog(null, "Saldo actual: $" + cuenta.consultarSaldo());
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida.");
                    break;
            }
        }

        JOptionPane.showMessageDialog(null, "Gracias por usar el sistema :D");
    }
}