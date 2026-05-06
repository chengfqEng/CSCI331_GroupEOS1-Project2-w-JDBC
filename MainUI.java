// Chat-GPT Generated Code

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class MainUI extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private JButton loadButton;
    private JTextField UserAuthoKey;

    public MainUI() {
        setTitle("Executing Project2");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        model = new DefaultTableModel();
        table = new JTable(model);
        
        UserAuthoKey = new JTextField(10);
        loadButton = new JButton("Run Project2");

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Authorization Key:"));
        topPanel.add(UserAuthoKey);
        topPanel.add(loadButton);

          
        loadButton.addActionListener(e -> exeProject2());

        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        

        
        
        
        
        
        
        
        /*loadButton = new JButton("Load Top 10 People");

        loadButton.addActionListener(e -> loadPeople());

        setLayout(new BorderLayout());
        add(loadButton, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);*/
    }

    private void exeProject2() {
        String connectionURL =
            "jdbc:sqlserver://localhost:8088;"
            + "databaseName=BIClass;"
            + "user=sa;"
            + "password=Cheeselike2@;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";

        // Change this query to your real table/column names
        
        
        try {

        	Connection con = DriverManager.getConnection(connectionURL);
            
            
            int authKey = Integer.parseInt(UserAuthoKey.getText());

            
            
            CallableStatement stmt1 = con.prepareCall("{call Project2.ShowTableStatusRowCount(?)}");
            stmt1.setInt(1, authKey);
            stmt1.execute();
            

            JOptionPane.showMessageDialog(this, " ShowTableStatusRowCount executed successfully!");
            
           CallableStatement stmt2 = con.prepareCall("{call Project2.LoadStarSchemaData(?)}");
           stmt2.setInt(1, authKey);
           stmt2.execute();
          JOptionPane.showMessageDialog(this, "LoadStarSchemaData executed successfully!");
          //  
        /*   ResultSetMetaData meta = rs.getMetaData();
            int columnCount = meta.getColumnCount();

           model.setRowCount(0);
           model.setColumnCount(0);

           for (int i = 1; i <= columnCount; i++) {
               model.addColumn(meta.getColumnName(i));
            }

           while (rs.next()) {
                Object[] row = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                 row[i - 1] = rs.getObject(i);
               }
         model.addRow(row);
           }
           */

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
            );
            ex.printStackTrace();
        }
    }

  /* public static DefaultTableModel buildTableModel(ResultSet rs)throwa SQLException{
	   ResultSetMetaData metaData = rs.getMetaData();
	    int columnCount = metaData.getColumnCount();
	    String[] columnNames = new String[columnCount];
	   
	   for (int i =1; i <= columnCount; i++) {
		   columnNames[i-1] = metaData.getColumnName(i);
	   }
	   DefaultTableModel model = new DefaultTableModel(columnNames, 0);
	   
	   While (rs.next()){
		   
	   }
   }
   */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainUI().setVisible(true);
        });
        
    }
}