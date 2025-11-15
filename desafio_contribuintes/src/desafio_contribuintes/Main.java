package desafio_contribuintes;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos contribuintes você vai digitar? ");
        int n = sc.nextInt();

        List<TaxPayer> list = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            System.out.println("Digite os dados do " + i + "o contribuinte:");
            System.out.print("Renda anual com salário: ");
            double salary = sc.nextDouble();
            System.out.print("Renda anual com prestação de serviço: ");
            double services = sc.nextDouble();
            System.out.print("Renda anual com ganho de capital: ");
            double capital = sc.nextDouble();
            System.out.print("Gastos médicos: ");
            double health = sc.nextDouble();
            System.out.print("Gastos educacionais: ");
            double education = sc.nextDouble();

            TaxPayer tp = new TaxPayer(salary, services, capital, health, education);
            list.add(tp);
        }

        System.out.println();

        for (int i = 0; i < list.size(); i++) {
            TaxPayer tp = list.get(i);
            System.out.println("Resumo do " + (i + 1) + "o contribuinte:");
            System.out.printf("Imposto bruto total: %.2f%n", tp.grossTax());
            System.out.printf("Abatimento: %.2f%n", tp.taxRebate());
            System.out.printf("Imposto devido: %.2f%n", tp.netTax());
        }

        sc.close();
    }
}


