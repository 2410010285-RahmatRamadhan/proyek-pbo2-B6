/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.beanzy.service;

/** Dilempar ketika aturan bisnis penjualan dilanggar. Pesannya langsung ditampilkan ke kasir. */
public class AturanPenjualanException extends RuntimeException {

    public AturanPenjualanException(String pesan) {
        super(pesan);
    }
}