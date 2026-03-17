public class Principal {
    public static void main(String[] args) {

        ContaBancaria conta1 = new ContaBancaria();
        conta1.setNumeroConta(102025);
        conta1.setSaldoConta(1000);
        conta1.setTitular("João de Santo Cristo");

        System.out.println(" Número da Conta: " + conta1.getNumeroConta());
        System.out.println(" Saldo em Conta: " + conta1.getSaldoConta() );
        System.out.println(" Nome do Titutlar: " + conta1.getTitular());


    }
}