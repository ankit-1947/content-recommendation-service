package io.github.ankit1947.movie_recommendation_service;

public class Function {

    public static double cosineSimilarity(double[] vectorA, double[] vectorB) {
        if (vectorA.length != vectorB.length) {
            throw new IllegalArgumentException("Vectors must be of the same length");
        }

        double dotProduct = 0.0;
        double normA = 0.0;
        double normB = 0.0;

        for (int i = 0; i < vectorA.length; i++) {
            dotProduct += vectorA[i] * vectorB[i];
            normA += Math.pow(vectorA[i], 2);
            normB += Math.pow(vectorB[i], 2);
        }

        return dotProduct / (Math.sqrt(normA) * Math.sqrt(normB));
    }

    public static void main(String[] args) {
        double[] a = {2, 2, 0};
        double[] b = {4, 4, 0};   // Expected: 1

        System.out.println(cosineSimilarity(a, b));

        double[] c = {2, 0, 0};
        double[] d = {0, 2, 0};   // Expected: 0
        System.out.println(cosineSimilarity(c, d));

        double[] e = {2, 0, 0};
        double[] f = {-2, 0, 0};  // Expected: -1
        System.out.println(cosineSimilarity(e, f));

    }
}
