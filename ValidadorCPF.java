public class ValidadorCPF {

    public boolean validar(String cpf) {
        if (cpf == null || cpf.length() != 11) return false;
        if (cpf.chars().distinct().count() == 1) return false;

        int soma = 0;
        for (int i = 0; i < 9; i++)
            soma += (cpf.charAt(i) - '0') * (10 - i);
        int primeiroDigito = (soma * 10 % 11) % 10;

        soma = 0;
        for (int i = 0; i < 10; i++)
            soma += (cpf.charAt(i) - '0') * (11 - i);
        int segundoDigito = (soma * 10 % 11) % 10;

        return primeiroDigito == (cpf.charAt(9) - '0')
            && segundoDigito == (cpf.charAt(10) - '0');
    }
}
