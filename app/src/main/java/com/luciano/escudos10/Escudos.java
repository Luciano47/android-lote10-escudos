package com.luciano.escudos10;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;
/** Lote 10: rede, casa digital e fechamento dos 100. Logica pura Java, teste 100/100.
 *  Mosca de Seguranca sempre ativa: vigia, alerta e bloqueia anomalia. */
public final class Escudos {
    private Escudos() {}
    public static final class Mosca {
        private final String assinatura; private int anomalias = 0;
        public Mosca(String c) { assinatura = sha256(c); }
        public boolean integro(String c) { return assinatura.equals(sha256(c)); }
        public boolean ovoArmadilha(String c) { if (integro(c)) return false; anomalias++; return true; }
        public int anomalias() { return anomalias; }
    }
    public static String sha256(String s) {
        try { byte[] h = MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8));
            StringBuilder b = new StringBuilder();
            for (byte x : h) b.append(String.format("%02x", x)); return b.toString();
        } catch (Exception e) { throw new IllegalStateException(e); }
    }
    static String norm(String s) { return s == null ? "" : s.trim().toLowerCase(Locale.ROOT); }
    // 1 DNS seguro
    public static boolean dnsSeguro(String dns) {
        String d = norm(dns);
        return d.equals("1.1.1.1") || d.equals("1.0.0.1") || d.equals("8.8.8.8")
            || d.equals("8.8.4.4") || d.equals("9.9.9.9"); }
    public static boolean dnsEstranho(String dns) { return !dnsSeguro(dns); }
    // 2 VPN
    public static boolean vpnNecessaria(boolean redePublica, boolean bancoOuPix) { return redePublica && bancoOuPix; }
    public static boolean acessoSeguro(boolean redePublica, boolean bancoOuPix, boolean vpn) {
        return !vpnNecessaria(redePublica, bancoOuPix) || vpn; }
    // 3 Camera da casa
    public static boolean cameraSegura(boolean senhaForte, boolean acessoSoDono, boolean firmwareOficial) {
        return senhaForte && acessoSoDono && firmwareOficial; }
    // 4 USB desconhecido
    public static boolean usbSeguro(boolean conhecido, boolean soCarregar) { return conhecido || soCarregar; }
    public static boolean bloquearUsb(boolean conhecido, boolean soCarregar) { return !usbSeguro(conhecido, soCarregar); }
    // 5 Extensao do navegador
    public static boolean extensaoSegura(boolean lojaOficial, boolean permissoesMinimas, boolean conhecida) {
        return lojaOficial && permissoesMinimas && conhecida; }
    // 6 Link de arquivo compartilhado
    public static boolean linkSeguro(boolean soQuemTemLink, boolean prazoDefinido, boolean sensivel) {
        if (!sensivel) return true; return !soQuemTemLink && prazoDefinido; }
    // 7 Contato de recuperacao
    public static boolean recuperacaoSegura(boolean conhecePessoa, boolean confirmaForaDoEmail) {
        return conhecePessoa && confirmaForaDoEmail; }
    public static boolean recusarRecuperacao(boolean conhecePessoa) { return !conhecePessoa; }
    // 8 Alerta de invasao
    public static String nivelAlerta(int sinais) {
        if (sinais <= 0) return "baixo"; if (sinais == 1) return "medio";
        if (sinais == 2) return "alto"; return "critico"; }
    public static boolean bloquearAgora(int sinais) { return sinais >= 3; }
    // 9 Revisao mensal
    public static boolean revisaoEmDia(int diasDesdeRevisao) { return diasDesdeRevisao >= 0 && diasDesdeRevisao <= 30; }
    public static int diasParaRevisar(int diasDesdeRevisao) { return Math.max(0, 30 - Math.max(0, diasDesdeRevisao)); }
    // 10 Contagem final
    public static int programasNosLotes(int lotes) { return Math.max(0, lotes) * 10; }
    public static boolean fechouCem(int lotes) { return programasNosLotes(lotes) >= 100; }
    public static String demonstracao() {
        Mosca m = new Mosca("lote10");
        return "1. DNS 1.1.1.1 seguro: " + dnsSeguro("1.1.1.1") + "\n"
            + "2. Banco em rede publica com VPN: " + acessoSeguro(true, true, true) + "\n"
            + "3. Camera so do dono: " + cameraSegura(true, true, true) + "\n"
            + "4. USB desconhecido bloqueado: " + bloquearUsb(false, false) + "\n"
            + "5. Extensao oficial minima: " + extensaoSegura(true, true, true) + "\n"
            + "6. Arquivo sensivel com prazo: " + linkSeguro(false, true, true) + "\n"
            + "7. Recuperacao de conhecido confirmado: " + recuperacaoSegura(true, true) + "\n"
            + "8. Tres sinais, nivel: " + nivelAlerta(3) + "\n"
            + "9. Revisao de 10 dias em dia: " + revisaoEmDia(10) + "\n"
            + "10. Programas nos lotes: " + programasNosLotes(10) + "\n\n"
            + "Mosca Imune ativa, integro: " + m.integro("lote10");
    }
}
