package exercise2_2_3.src;
public class question_A{
    public static void main(String[] args) {
        double[][] matrice1 = 
        {
            {3,4},
            {5,6}
        };
        double[][] matrice2 = 
        {
            {3,4,5}, 
            {3,4,8}, 
            {5,7,9}
        };
        double[][] matrice3 = 
        {
            {5,9,5,7,7}, 
            {3,4,8,9,8}, 
            {9,8,7,5,3}, 
            {3,2,1,4,4}
        };

        matrice1 = divideElements(matrice1);
        matrice2 = divideElements(matrice2);
        matrice3 = divideElements(matrice3);

        output(matrice1);
        output(matrice2);
        output(matrice3);
    }

    public static double[][] divideElements(double[][] matrice)
    {
        int index = matrice.length - 1;
        int lastIndex = matrice[index].length - 1;
        double num = matrice[index][lastIndex] * matrice[index][lastIndex];
        for(int i = 0; i < matrice.length; i++)
        {
            for(int k = 0; k < matrice[i].length; k++)
            {
                matrice[i][k] = matrice[i][k] / num;
            }
        }
        return matrice;
    }

    public static void output(double[][] matrice)
    {
        System.out.printf("The matrice[%d] elements: ", matrice.length - 1);
        for(int i = 0; i < matrice.length; i++)
        {
            for(int k = 0; k < matrice[i].length; k++)
            {
                System.out.printf("%.2f ",matrice[i][k]);
            }
        }
        System.out.println();
    }
}