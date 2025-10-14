
package hw4;

import java.io.*;

public class ProcessHandler {

    public static void getFolderListing(String folderName, boolean details) throws Exception
    {

        String[] lscommand = {"ls"};
        String[] lsalcommand = {"ls", "-al"};
        
        String[] command;

        File targetDirectory = new File(folderName);

       // Check if the directory exists and is a directory
        if (!targetDirectory.exists()) {
            System.err.println(folderName + " does not exist.");
            return;
        }
        // Check if the directory exists and is a directory
        if (!targetDirectory.isDirectory()) {
            System.err.println(folderName + " is not a folder.");
            return;
        }

        // Determine which command to run.
        if (details == true)
        {
            command =  lsalcommand;
            System.out.println("running " + command[0] + " " + command[1] +  " on " + folderName);
        }
        else
        {
            command = lscommand;
            System.out.println("running " + command[0] + " on " + folderName);
        }
   
        // Run the command.
        try {
                ProcessBuilder pb = new ProcessBuilder(command);

                pb.directory(targetDirectory);

                Process process = pb.start();

                // process.getInputStream(); returns data from the launched processes stdout
                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                String line;

                while (( line = reader.readLine()) != null){
                    System.out.println(line);
                }

                int exitCode = process.waitFor();
                System.out.println("Exited with code: " + exitCode); 

        } catch (Exception e) {
                 e.printStackTrace();
                 throw e;
        }
      
    }

    public static String[] getJavaVersion()
    {
        String[] command = {"java", "--version"};
        String[] output = new String[3];

        int index = 0;
        // Run the command.
        try {
                Process process = Runtime.getRuntime().exec(command);

                // process.getInputStream(); returns data from the launched processes stdout
                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                String line;

                while ((line = reader.readLine()) != null) 
                {
                    output[index] = line;
                    index+=1;
                    //System.out.println(line);
                }

                return output;

        } catch (Exception e) {
                 e.printStackTrace();
                 return null;
        }
    }
}
