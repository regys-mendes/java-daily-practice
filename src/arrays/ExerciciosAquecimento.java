package arrays;

public class ExerciciosAquecimento {
    public static void main(String[] args) {

        int[] numbers = {10, 45, 3, 67, 22};
        System.out.println(secondLargest(numbers));

    }

    public static int secondLargest(int[] numbers) {

        int maior = 0;
        int segundoMaior = 0;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] > maior) {
                segundoMaior = maior;
                maior = numbers[i];
            }

        }
        return segundoMaior;
    }

}
