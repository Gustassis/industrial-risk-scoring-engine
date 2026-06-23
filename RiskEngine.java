import java.util.Scanner;

public class RiskEngine {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Industrial Risk Scoring Engine ===");
        System.out.println();

        System.out.print("Equipment name: ");
        String equipment = scanner.nextLine();

        System.out.print("Days since last maintenance: ");
        int daysSinceMaintenance = scanner.nextInt();

        System.out.print("Number of failures in the last month: ");
        int failuresLastMonth = scanner.nextInt();

        System.out.print("Current OEE (0 to 100): ");
        double oee = scanner.nextDouble();

        System.out.print("Rejection rate in % (0 to 100): ");
        double rejectionRate = scanner.nextDouble();

        System.out.print("Continuous operating hours: ");
        int operatingHours = scanner.nextInt();

        System.out.print("Security incidents this shift: ");
        int securityIncidents = scanner.nextInt();

        System.out.print("Operator overtime hours this week: ");
        int overtimeHours = scanner.nextInt();

        // Score calculation
        int score = 0;
        String mainCause = "";
        int highestPoints = 0;

        // Days since maintenance (max 20 points)
        int maintenancePoints = 0;
        if (daysSinceMaintenance > 90)
            maintenancePoints = 20;
        else if (daysSinceMaintenance > 60)
            maintenancePoints = 15;
        else if (daysSinceMaintenance > 30)
            maintenancePoints = 10;
        else
            maintenancePoints = 2;

        // Failures last month (max 20 points)
        int failurePoints = 0;
        if (failuresLastMonth > 5)
            failurePoints = 20;
        else if (failuresLastMonth > 3)
            failurePoints = 15;
        else if (failuresLastMonth > 1)
            failurePoints = 8;
        else
            failurePoints = 0;

        // OEE - lower is worse (max 20 points)
        int oeePoints = 0;
        if (oee < 40)
            oeePoints = 20;
        else if (oee < 60)
            oeePoints = 14;
        else if (oee < 75)
            oeePoints = 7;
        else
            oeePoints = 0;

        // Rejection rate (max 15 points)
        int rejectionPoints = 0;
        if (rejectionRate > 10)
            rejectionPoints = 15;
        else if (rejectionRate > 5)
            rejectionPoints = 10;
        else if (rejectionRate > 2)
            rejectionPoints = 5;
        else
            rejectionPoints = 0;

        // Operating hours (max 10 points)
        int hoursPoints = 0;
        if (operatingHours > 16)
            hoursPoints = 10;
        else if (operatingHours > 10)
            hoursPoints = 6;
        else if (operatingHours > 6)
            hoursPoints = 3;
        else
            hoursPoints = 0;

        // Security incidents (max 10 points)
        int securityPoints = securityIncidents * 5;
        if (securityPoints > 10)
            securityPoints = 10;

        // Overtime hours (max 5 points)
        int overtimePoints = 0;
        if (overtimeHours > 15)
            overtimePoints = 5;
        else if (overtimeHours > 8)
            overtimePoints = 3;
        else
            overtimePoints = 0;

        score = maintenancePoints + failurePoints + oeePoints +
                rejectionPoints + hoursPoints + securityPoints + overtimePoints;
    

    // Main cause identification
    int[] points = { maintenancePoints, failurePoints, oeePoints, rejectionPoints, hoursPoints, securityPoints,
            overtimePoints };
String[] causes = {"Maintenance overdue", "High failure rate", "Low OEE", "High rejection rate", "Excessive operating hours", "Security incidents", "Operator fatigue"};

    for(
    int i = 0;i<points.length;i++)
    {
        if (points[i] > highestPoints) {
            highestPoints = points[i];
            mainCause = causes[i];
        }
    }

    // Risk level
    String riskLevel = "";
    String recommendation = "";

    if(score<=25)
    {
        riskLevel = "LOW";
        recommendation = "Continue normal monitoring.";
    }else if(score<=50)
    {
        riskLevel = "MEDIUM";
        recommendation = "Schedule preventive maintenance within 15 days.";
    }else if(score<=75)
    {
        riskLevel = "HIGH";
        recommendation = "Immediate inspection required. Reduce operating load.";
    }else
    {
        riskLevel = "CRITICAL";
        recommendation = "STOP EQUIPMENT. Emergency maintenance required.";
    }

    // Report
    System.out.println();System.out.println("==========================================");
    System.out.println("        OPERATIONAL RISK REPORT");
    System.out.println("==========================================");
    System.out.println("Equipment   : "+equipment);
    System.out.println("Score       : "+score+" / 100");
    System.out.println("Risk level  : "+riskLevel);
    System.out.println("Main cause  : "+mainCause);
    System.out.println("Action      : "+recommendation);
    System.out.println("==========================================");
    }
  }
