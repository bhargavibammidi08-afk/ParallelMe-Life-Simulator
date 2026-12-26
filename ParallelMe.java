import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class ParallelMe extends JFrame {

    // ---------------- PROFILE MODULE ----------------

    static class UserProfile {
        private String name;
        private int age;
        private String personality;

        public UserProfile(String name, int age, String personality) {
            this.name = name;
            this.age = age;
            this.personality = personality;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public String getPersonality() {
            return personality;
        }
    }

    // ---------------- LIFE STATISTICS MODULE ----------------

    static class LifeStats {
        private int happiness = 50;
        private int wealth = 40;
        private int career = 20;
        private int health = 70;
        private int knowledge = 40;
        private int relationships = 50;
        private int stress = 30;

        public void update(int happiness, int wealth, int career,
                           int health, int knowledge,
                           int relationships, int stress) {

            this.happiness = limit(this.happiness + happiness);
            this.wealth = limit(this.wealth + wealth);
            this.career = limit(this.career + career);
            this.health = limit(this.health + health);
            this.knowledge = limit(this.knowledge + knowledge);
            this.relationships = limit(this.relationships + relationships);
            this.stress = limit(this.stress + stress);
        }

        private int limit(int value) {
            return Math.max(0, Math.min(100, value));
        }

        public int getHappiness() {
            return happiness;
        }

        public int getWealth() {
            return wealth;
        }

        public int getCareer() {
            return career;
        }

        public int getHealth() {
            return health;
        }

        public int getKnowledge() {
            return knowledge;
        }

        public int getRelationships() {
            return relationships;
        }

        public int getStress() {
            return stress;
        }
    }

    // ---------------- LIFE EVENT MODULE ----------------

    static class LifeEvent {
        private String stage;
        private String question;
        private String[] choices;

        public LifeEvent(String stage, String question, String[] choices) {
            this.stage = stage;
            this.question = question;
            this.choices = choices;
        }

        public String getStage() {
            return stage;
        }

        public String getQuestion() {
            return question;
        }

        public String[] getChoices() {
            return choices;
        }
    }

    // ---------------- CHOICE EFFECT MODULE ----------------

    static class ChoiceEffect {
        private int happiness;
        private int wealth;
        private int career;
        private int health;
        private int knowledge;
        private int relationships;
        private int stress;

        public ChoiceEffect(int happiness, int wealth, int career,
                            int health, int knowledge,
                            int relationships, int stress) {
            this.happiness = happiness;
            this.wealth = wealth;
            this.career = career;
            this.health = health;
            this.knowledge = knowledge;
            this.relationships = relationships;
            this.stress = stress;
        }

        public void applyTo(LifeStats stats) {
            stats.update(
                    happiness,
                    wealth,
                    career,
                    health,
                    knowledge,
                    relationships,
                    stress
            );
        }
    }

    // ---------------- LIFE PATH MODULE ----------------

    static class LifePath {
        private String pathName;
        private LifeStats stats;
        private StringBuilder decisions;

        public LifePath(String pathName) {
            this.pathName = pathName;
            this.stats = new LifeStats();
            this.decisions = new StringBuilder();
        }

        public void addDecision(String decision) {
            decisions.append(decision).append("\n");
        }

        public String getPathName() {
            return pathName;
        }

        public LifeStats getStats() {
            return stats;
        }

        public String getDecisions() {
            return decisions.toString();
        }
    }

    // ---------------- RANDOM EVENT MODULE ----------------

    static class RandomEventGenerator {
        private Random random = new Random();

        public String generateRandomEvent(LifeStats stats) {
            int eventNumber = random.nextInt(6);

            switch (eventNumber) {
                case 0:
                    stats.update(10, 15, 5, 0, 5, 5, -5);
                    return "You received an unexpected scholarship.";

                case 1:
                    stats.update(-5, -15, 0, -5, 0, 0, 10);
                    return "You faced an unexpected financial problem.";

                case 2:
                    stats.update(5, 10, 15, 0, 5, 0, 5);
                    return "You received a job promotion.";

                case 3:
                    stats.update(10, 0, 0, 10, 0, 10, -10);
                    return "You started following a healthy lifestyle.";

                case 4:
                    stats.update(5, 5, 10, 0, 10, 10, 5);
                    return "You met a valuable mentor.";

                default:
                    stats.update(-10, 0, -5, -10, 0, -5, 15);
                    return "You experienced a stressful personal situation.";
            }
        }
    }

    // ---------------- SIMULATION ENGINE MODULE ----------------

    static class SimulationEngine {
        private UserProfile profile;
        private LifePath lifePath;
        private RandomEventGenerator randomEventGenerator;

        public SimulationEngine(UserProfile profile) {
            this.profile = profile;
            this.lifePath = new LifePath("Main Life Path");
            this.randomEventGenerator = new RandomEventGenerator();
        }

        public void applyEducationChoice(int choice) {
            switch (choice) {
                case 1:
                    lifePath.getStats().update(
                            5, 0, 5, 0, 25, 0, 5
                    );
                    lifePath.addDecision("Studied Computer Science");
                    break;

                case 2:
                    lifePath.getStats().update(
                            5, 10, 10, 0, 15, 0, 5
                    );
                    lifePath.addDecision("Studied Business");
                    break;

                case 3:
                    lifePath.getStats().update(
                            20, 0, 0, 0, 10, 5, -5
                    );
                    lifePath.addDecision("Followed a creative passion");
                    break;
            }
        }

        public void applyCareerChoice(int choice) {
            switch (choice) {
                case 1:
                    lifePath.getStats().update(
                            5, 20, 25, -5, 10, 0, 15
                    );
                    lifePath.addDecision("Joined a software company");
                    break;

                case 2:
                    lifePath.getStats().update(
                            15, 5, 30, -10, 15, 5, 25
                    );
                    lifePath.addDecision("Started a technology business");
                    break;

                case 3:
                    lifePath.getStats().update(
                            10, -10, 10, 0, 30, 0, -5
                    );
                    lifePath.addDecision("Pursued higher studies");
                    break;
            }
        }

        public void applyPersonalChoice(int choice) {
            switch (choice) {
                case 1:
                    lifePath.getStats().update(
                            10, -5, 0, 20, 0, 10, -15
                    );
                    lifePath.addDecision("Focused on health and fitness");
                    break;

                case 2:
                    lifePath.getStats().update(
                            15, 0, 0, 0, 0, 25, -5
                    );
                    lifePath.addDecision("Focused on family and relationships");
                    break;

                case 3:
                    lifePath.getStats().update(
                            5, 20, 15, -10, 5, -5, 20
                    );
                    lifePath.addDecision("Focused strongly on wealth and career");
                    break;
            }
        }

        public String addRandomEvent() {
            String event = randomEventGenerator.generateRandomEvent(
                    lifePath.getStats()
            );

            lifePath.addDecision("Random event: " + event);
            return event;
        }

        public UserProfile getProfile() {
            return profile;
        }

        public LifePath getLifePath() {
            return lifePath;
        }
    }

    // ---------------- GUI VARIABLES ----------------

    private CardLayout cardLayout;
    private JPanel mainPanel;

    private JTextField nameField;
    private JTextField ageField;
    private JComboBox<String> personalityBox;

    private JLabel stageLabel;
    private JLabel questionLabel;
    private JButton choiceButton1;
    private JButton choiceButton2;
    private JButton choiceButton3;

    private JTextArea resultArea;

    private SimulationEngine engine;
    private int currentStage = 0;

    // ---------------- CONSTRUCTOR ----------------

    public ParallelMe() {
        setTitle("Parallel Me - Alternate Life Simulator");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createWelcomePanel(), "WELCOME");
        mainPanel.add(createProfilePanel(), "PROFILE");
        mainPanel.add(createSimulationPanel(), "SIMULATION");
        mainPanel.add(createResultPanel(), "RESULT");

        add(mainPanel);
        cardLayout.show(mainPanel, "WELCOME");
    }

    // ---------------- WELCOME SCREEN ----------------

    private JPanel createWelcomePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(25, 35, 70));

        JLabel title = new JLabel(
                "<html><center>PARALLEL ME<br>" +
                "<small>Alternate-Life Simulator</small></center></html>",
                SwingConstants.CENTER
        );

        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 40));

        JButton startButton = new JButton("Start Simulation");
        startButton.setFont(new Font("Arial", Font.BOLD, 18));

        startButton.addActionListener(e ->
                cardLayout.show(mainPanel, "PROFILE")
        );

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(25, 35, 70));
        buttonPanel.add(startButton);

        panel.add(title, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    // ---------------- PROFILE SCREEN ----------------

    private JPanel createProfilePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(235, 242, 255));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel heading = new JLabel("Create Your Virtual Profile");
        heading.setFont(new Font("Arial", Font.BOLD, 26));

        nameField = new JTextField(20);
        ageField = new JTextField(20);

        personalityBox = new JComboBox<>(
                new String[]{"Ambitious", "Creative", "Balanced", "Adventurous"}
        );

        JButton createButton = new JButton("Create Profile");

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(heading, gbc);

        gbc.gridwidth = 1;

        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(new JLabel("Enter your name:"), gbc);

        gbc.gridx = 1;
        panel.add(nameField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(new JLabel("Enter your age:"), gbc);

        gbc.gridx = 1;
        panel.add(ageField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        panel.add(new JLabel("Select personality:"), gbc);

        gbc.gridx = 1;
        panel.add(personalityBox, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(createButton, gbc);

        createButton.addActionListener(this::createProfile);

        return panel;
    }

    private void createProfile(ActionEvent event) {
        String name = nameField.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your name."
            );
            return;
        }

        int age;

        try {
            age = Integer.parseInt(ageField.getText().trim());

            if (age <= 0 || age > 100) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException exception) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid age between 1 and 100."
            );
            return;
        }

        String personality =
                personalityBox.getSelectedItem().toString();

        UserProfile profile =
                new UserProfile(name, age, personality);

        engine = new SimulationEngine(profile);
        currentStage = 0;

        displayStage();
        cardLayout.show(mainPanel, "SIMULATION");
    }

    // ---------------- SIMULATION SCREEN ----------------

    private JPanel createSimulationPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(Color.WHITE);

        stageLabel = new JLabel("Life Stage");
        stageLabel.setFont(new Font("Arial", Font.BOLD, 24));
        stageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        questionLabel = new JLabel("Question");
        questionLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        questionLabel.setHorizontalAlignment(SwingConstants.CENTER);

        choiceButton1 = new JButton();
        choiceButton2 = new JButton();
        choiceButton3 = new JButton();

        choiceButton1.setFont(new Font("Arial", Font.PLAIN, 16));
        choiceButton2.setFont(new Font("Arial", Font.PLAIN, 16));
        choiceButton3.setFont(new Font("Arial", Font.PLAIN, 16));

        choiceButton1.addActionListener(e -> processChoice(1));
        choiceButton2.addActionListener(e -> processChoice(2));
        choiceButton3.addActionListener(e -> processChoice(3));

        JPanel choicePanel = new JPanel(new GridLayout(3, 1, 10, 10));
        choicePanel.setBackground(Color.WHITE);
        choicePanel.add(choiceButton1);
        choicePanel.add(choiceButton2);
        choicePanel.add(choiceButton3);

        panel.add(stageLabel, BorderLayout.NORTH);
        panel.add(questionLabel, BorderLayout.CENTER);
        panel.add(choicePanel, BorderLayout.SOUTH);

        return panel;
    }

    private void displayStage() {
        if (currentStage == 0) {
            stageLabel.setText("Life Stage 1: Education");
            questionLabel.setText(
                    "<html><center>You completed intermediate education." +
                    "<br>What will you do next?</center></html>"
            );

            choiceButton1.setText("Study Computer Science");
            choiceButton2.setText("Study Business");
            choiceButton3.setText("Follow a creative passion");

        } else if (currentStage == 1) {
            stageLabel.setText("Life Stage 2: Career");
            questionLabel.setText(
                    "<html><center>You completed your degree." +
                    "<br>What will you do?</center></html>"
            );

            choiceButton1.setText("Join a software company");
            choiceButton2.setText("Start a technology business");
            choiceButton3.setText("Pursue higher studies");

        } else if (currentStage == 2) {
            stageLabel.setText("Life Stage 3: Personal Life");
            questionLabel.setText(
                    "<html><center>How will you manage your personal life?" +
                    "</center></html>"
            );

            choiceButton1.setText("Focus on health and fitness");
            choiceButton2.setText("Focus on family and relationships");
            choiceButton3.setText("Focus strongly on wealth and career");
        }
    }

    private void processChoice(int choice) {
        if (currentStage == 0) {
            engine.applyEducationChoice(choice);
            currentStage++;

            JOptionPane.showMessageDialog(
                    this,
                    "Education choice recorded.\n" +
                    "A random life event may occur next."
            );

            String randomEvent = engine.addRandomEvent();

            JOptionPane.showMessageDialog(
                    this,
                    "Random Life Event:\n" + randomEvent
            );

            displayStage();

        } else if (currentStage == 1) {
            engine.applyCareerChoice(choice);
            currentStage++;

            JOptionPane.showMessageDialog(
                    this,
                    "Career choice recorded."
            );

            displayStage();

        } else if (currentStage == 2) {
            engine.applyPersonalChoice(choice);

            JOptionPane.showMessageDialog(
                    this,
                    "Personal life choice recorded."
            );

            displayResult();
            cardLayout.show(mainPanel, "RESULT");
        }
    }

    // ---------------- RESULT SCREEN ----------------

    private JPanel createResultPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(new Color(245, 248, 255));

        JLabel heading = new JLabel(
                "Final Life Report",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 28));

        resultArea = new JTextArea();
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 16));
        resultArea.setEditable(false);
        resultArea.setLineWrap(true);
        resultArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(resultArea);

        JButton saveButton = new JButton("Save Report");
        JButton restartButton = new JButton("Restart");

        saveButton.addActionListener(e -> saveReport());

        restartButton.addActionListener(e -> restartSimulation());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(saveButton);
        buttonPanel.add(restartButton);

        panel.add(heading, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void displayResult() {
        UserProfile profile = engine.getProfile();
        LifeStats stats = engine.getLifePath().getStats();

        String lifeType = calculateLifeType(stats);
        String strongArea = calculateStrongArea(stats);
        String improvementArea = calculateImprovementArea(stats);

        StringBuilder report = new StringBuilder();

        report.append("==================================================\n");
        report.append("                 FINAL LIFE REPORT\n");
        report.append("==================================================\n\n");

        report.append("Name: ").append(profile.getName()).append("\n");
        report.append("Age: ").append(profile.getAge()).append("\n");
        report.append("Personality: ").append(profile.getPersonality()).append("\n\n");

        report.append("LIFE STATISTICS\n");
        report.append("------------------------------\n");
        report.append("Happiness:      ")
                .append(stats.getHappiness()).append("/100\n");

        report.append("Wealth:         ")
                .append(stats.getWealth()).append("/100\n");

        report.append("Career:         ")
                .append(stats.getCareer()).append("/100\n");

        report.append("Health:         ")
                .append(stats.getHealth()).append("/100\n");

        report.append("Knowledge:      ")
                .append(stats.getKnowledge()).append("/100\n");

        report.append("Relationships:  ")
                .append(stats.getRelationships()).append("/100\n");

        report.append("Stress:         ")
                .append(stats.getStress()).append("/100\n\n");

        report.append("LIFE TYPE\n");
        report.append("------------------------------\n");
        report.append(lifeType).append("\n\n");

        report.append("STRONG AREA\n");
        report.append("------------------------------\n");
        report.append(strongArea).append("\n\n");

        report.append("NEEDS IMPROVEMENT\n");
        report.append("------------------------------\n");
        report.append(improvementArea).append("\n\n");

        report.append("DECISIONS TAKEN\n");
        report.append("------------------------------\n");
        report.append(engine.getLifePath().getDecisions());

        reportAreaSetText(report.toString());
    }

    private void reportAreaSetText(String text) {
        resultArea.setText(text);
        resultArea.setCaretPosition(0);
    }

    // ---------------- RESULT ANALYSIS MODULE ----------------

    private String calculateLifeType(LifeStats stats) {
        if (stats.getCareer() >= 75 && stats.getStress() >= 70) {
            return "Successful but highly stressful";
        }

        if (stats.getHappiness() >= 75 && stats.getHealth() >= 70) {
            return "Balanced and happy life";
        }

        if (stats.getWealth() >= 75 && stats.getCareer() >= 75) {
            return "Financially successful life";
        }

        if (stats.getKnowledge() >= 75) {
            return "Knowledge-oriented life";
        }

        if (stats.getRelationships() >= 75) {
            return "Family and relationship-oriented life";
        }

        return "A developing and unpredictable life";
    }

    private String calculateStrongArea(LifeStats stats) {
        int highest = stats.getHappiness();
        String area = "Happiness";

        if (stats.getWealth() > highest) {
            highest = stats.getWealth();
            area = "Wealth";
        }

        if (stats.getCareer() > highest) {
            highest = stats.getCareer();
            area = "Career";
        }

        if (stats.getHealth() > highest) {
            highest = stats.getHealth();
            area = "Health";
        }

        if (stats.getKnowledge() > highest) {
            highest = stats.getKnowledge();
            area = "Knowledge";
        }

        if (stats.getRelationships() > highest) {
            area = "Relationships";
        }

        return area + " is your strongest area.";
    }

    private String calculateImprovementArea(LifeStats stats) {
        int lowest = stats.getHappiness();
        String area = "Happiness";

        if (stats.getWealth() < lowest) {
            lowest = stats.getWealth();
            area = "Wealth";
        }

        if (stats.getCareer() < lowest) {
            lowest = stats.getCareer();
            area = "Career";
        }

        if (stats.getHealth() < lowest) {
            lowest = stats.getHealth();
            area = "Health";
        }

        if (stats.getKnowledge() < lowest) {
            lowest = stats.getKnowledge();
            area = "Knowledge";
        }

        if (stats.getRelationships() < lowest) {
            area = "Relationships";
        }

        return area + " needs more attention.";
    }

    // ---------------- FILE HANDLING MODULE ----------------

    private void saveReport() {
        try {
            FileWriter writer = new FileWriter("parallel_me_report.txt");
            writer.write(resultArea.getText());
            writer.close();

            JOptionPane.showMessageDialog(
                    this,
                    "Report saved as parallel_me_report.txt"
            );

        } catch (IOException exception) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error while saving the report."
            );
        }
    }

    // ---------------- RESTART MODULE ----------------

    private void restartSimulation() {
        nameField.setText("");
        ageField.setText("");
        personalityBox.setSelectedIndex(0);
        resultArea.setText("");

        cardLayout.show(mainPanel, "WELCOME");
    }

    // ---------------- MAIN METHOD ----------------

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ParallelMe application = new ParallelMe();
            application.setVisible(true);
        });
    }
}