public class ValidadorCPFTest {

    static int passou = 0;
    static int falhou = 0;

    public static void main(String[] args) {
        ValidadorCPF validador = new ValidadorCPF();

        testar("CPF valido deve retornar true",
                validador.validar("52998224725") == true);

        testar("CPF nulo deve retornar false",
                validador.validar(null) == false);

        testar("CPF vazio deve retornar false",
                validador.validar("") == false);

        testar("CPF com menos de 11 digitos deve retornar false",
                validador.validar("123") == false);

        testar("CPF com mais de 11 digitos deve retornar false",
                validador.validar("529982247251234") == false);

        testar("CPF com todos os digitos iguais deve retornar false",
                validador.validar("11111111111") == false);

        testar("CPF com digito verificador errado deve retornar false",
                validador.validar("52998224700") == false);

        System.out.println("\n--- Resultado ---");
        System.out.println("Passou: " + passou);
        System.out.println("Falhou: " + falhou);
    }

    static void testar(String descricao, boolean resultado) {
        if (resultado) {
            System.out.println("[PASSOU] " + descricao);
            passou++;
        } else {
            System.out.println("[FALHOU] " + descricao);
            falhou++;
        }
    }
}
