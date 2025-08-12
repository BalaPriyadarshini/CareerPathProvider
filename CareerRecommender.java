import java.util.*;

public class CareerRecommender {
    public static Map<String, Integer> recommendTopCareers(
            int coding, int creativity, int communication, int business, int math, int science, String interest) {

        Map<String, Integer> scores = new HashMap<>();
        scores.put("Software Engineer", coding * 2 + math);
        scores.put("UI/UX Designer", creativity * 2 + communication);
        scores.put("Digital Marketer", communication * 2 + creativity);
        scores.put("Financial Analyst", business * 2 + math);
        scores.put("Research Scientist", science * 2 + math);
        scores.put("Data Analyst", coding + math * 2 + business);

        // Boost scores based on interest
        switch (interest) {
            case "Technology" -> {
                scores.computeIfPresent("Software Engineer", (k, v) -> v + 3);
                scores.computeIfPresent("Data Analyst", (k, v) -> v + 2);
            }
            case "Design" -> {
                scores.computeIfPresent("UI/UX Designer", (k, v) -> v + 3);
                scores.computeIfPresent("Digital Marketer", (k, v) -> v + 1);
            }
            case "Marketing" -> {
                scores.computeIfPresent("Digital Marketer", (k, v) -> v + 3);
                scores.computeIfPresent("UI/UX Designer", (k, v) -> v + 1);
            }
            case "Finance" -> {
                scores.computeIfPresent("Financial Analyst", (k, v) -> v + 3);
                scores.computeIfPresent("Data Analyst", (k, v) -> v + 1);
            }
            case "Research" -> {
                scores.computeIfPresent("Research Scientist", (k, v) -> v + 3);
                scores.computeIfPresent("Data Analyst", (k, v) -> v + 1);
            }
        }

        // Sort scores in descending order
        List<Map.Entry<String, Integer>> sorted = new ArrayList<>(scores.entrySet());
        sorted.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        // Keep top 3
        Map<String, Integer> top3 = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> e : sorted) {
            top3.put(e.getKey(), e.getValue());
            if (top3.size() == 3) break;
        }
        return top3;
    }

    public static String getResources(String career) {
        return switch (career) {
            case "Software Engineer" -> "https://roadmap.sh, freeCodeCamp, LeetCode";
            case "UI/UX Designer" -> "https://www.behance.net, UX Crash Course, Figma tutorials";
            case "Digital Marketer" -> "Google Digital Garage, HubSpot Academy, Neil Patel";
            case "Financial Analyst" -> "Investopedia, CFA prep, Excel tutorials";
            case "Research Scientist" -> "Coursera Research Methods, ScienceDaily, Google Scholar";
            case "Data Analyst" -> "Kaggle, DataCamp, SQL for Data Analysis";
            default -> "LinkedIn Learning, Coursera, YouTube";
        };
    }
}
