public class RecommendationEngine {

    // A small class to hold one career recommendation
    public static class CareerResult {
        public String name;
        public int fitPercent;
        public String reason;
        public String skills;
        public String roadmap;

        public CareerResult(String name, int fitPercent, String reason, String skills, String roadmap) {
            this.name = name;
            this.fitPercent = fitPercent;
            this.reason = reason;
            this.skills = skills;
            this.roadmap = roadmap;
        }
    }

    public static CareerResult[] getTopCareers(int techScore, int creativeScore, int socialScore, int analyticScore) {

        // 1) Compute raw scores for each career based on quiz scores
        int softwareScore = techScore * 3 + analyticScore * 2;
        int dataScore     = analyticScore * 3 + techScore * 2 + socialScore;
        int uiuxScore     = creativeScore * 3 + techScore + socialScore;
        int marketingScore= socialScore * 3 + creativeScore * 2;
        int hrScore       = socialScore * 3 + analyticScore * 1;
        int baScore       = analyticScore * 2 + techScore * 2 + socialScore * 2;

        int[] rawScores = { softwareScore, dataScore, uiuxScore, marketingScore, hrScore, baScore };

        String[] names = {
            "Software Developer / Engineer",
            "Data Analyst / Data Scientist",
            "UI/UX Designer",
            "Digital Marketer",
            "HR / People Management",
            "Business Analyst"
        };

        String[] reasons = {
            "You showed strong technical and logical tendencies.",
            "You have high analytical thinking with decent technical orientation.",
            "You have strong creativity with some technical and social skills.",
            "You enjoy social interaction and creativity – ideal for marketing.",
            "You prefer working with people and understanding their needs.",
            "You have a balanced mix of analytical, technical and communication skills."
        };

        String[] skills = {
            "Java, Python, Data Structures, Algorithms, Problem Solving, Git",
            "Excel, SQL, Python, Statistics, Data Visualization (Power BI / Tableau)",
            "Figma, UI Design, UX Principles, Wireframing, Prototyping, Creative Tools",
            "SEO, Social Media Marketing, Content Writing, Google Ads, Analytics",
            "Communication Skills, Empathy, Conflict Management, HR Basics, Recruitment",
            "SQL, Excel, Documentation, Requirement Analysis, Communication, Domain Knowledge"
        };

        String[] roadmaps = {
            "1) Learn basic programming (Java/Python)\n2) Learn Data Structures & Algorithms\n3) Build 2–3 projects\n4) Do internships or coding contests\n5) Apply for Software Developer roles.",
            "1) Learn Excel & SQL\n2) Learn Python for data analysis\n3) Practice with datasets (Kaggle)\n4) Learn visualization tools (Power BI/Tableau)\n5) Apply for Data Analyst / Data Scientist roles.",
            "1) Learn design basics and UX principles\n2) Practice using Figma or similar tools\n3) Design app/web mockups\n4) Build a portfolio\n5) Apply for UI/UX Designer internships.",
            "1) Learn basics of Digital Marketing & SEO\n2) Practice social media content creation\n3) Learn Google Analytics & Ads\n4) Do small campaigns/freelance work\n5) Apply for Digital Marketing roles.",
            "1) Learn basics of HR and organizational behavior\n2) Improve communication & people skills\n3) Participate in college clubs/events\n4) Do HR internships\n5) Apply for HR/People Management roles.",
            "1) Learn SQL and Excel thoroughly\n2) Understand business workflows and documentation\n3) Learn basics of analytics and visualization\n4) Practice case studies\n5) Apply for Business Analyst roles."
        };

        // 2) Find maximum raw score to scale percentages
        int maxScore = 0;
        for (int s : rawScores) {
            if (s > maxScore) maxScore = s;
        }
        if (maxScore == 0) maxScore = 1; // avoid division by zero

        // 3) Create CareerResult objects with percentage
        CareerResult[] all = new CareerResult[6];
        for (int i = 0; i < 6; i++) {
            int percent = (int) Math.round(rawScores[i] * 100.0 / maxScore);
            all[i] = new CareerResult(names[i], percent, reasons[i], skills[i], roadmaps[i]);
        }

        // 4) Sort by percentage (simple bubble sort)
        for (int i = 0; i < all.length - 1; i++) {
            for (int j = 0; j < all.length - 1 - i; j++) {
                if (all[j].fitPercent < all[j + 1].fitPercent) {
                    CareerResult temp = all[j];
                    all[j] = all[j + 1];
                    all[j + 1] = temp;
                }
            }
        }

        // 5) Return top 3 careers
        CareerResult[] top3 = new CareerResult[3];
        top3[0] = all[0];
        top3[1] = all[1];
        top3[2] = all[2];

        return top3;
    }
}
