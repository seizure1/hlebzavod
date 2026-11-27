package hlebzavod;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainWindow extends JFrame {
    private JTabbedPane tabbedPane;
    private JTable tableWorkshops, tableEmployees, tableRawMaterials, tableProducts, tableAccounting, tableConsumption;

    public MainWindow() {
        super("Система управления хлебозаводом");
        setSize(1050, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        Database.testConnection();

        tabbedPane = new JTabbedPane();
        tableWorkshops = new JTable();
        tableEmployees = new JTable();
        tableRawMaterials = new JTable();
        tableProducts = new JTable();
        tableAccounting = new JTable();
        tableConsumption = new JTable(); 

        tabbedPane.addTab("Цеха", createTablePanel(tableWorkshops, "Цеха хлебозавода"));
        tabbedPane.addTab("Сотрудники", createTablePanel(tableEmployees, "Сотрудники"));
        tabbedPane.addTab("Сырье", createTablePanel(tableRawMaterials, "Сырье"));
        tabbedPane.addTab("Продукция", createTablePanel(tableProducts, "Продукция"));
        tabbedPane.addTab("Расход сырья", createTablePanel(tableConsumption, "Расход сырья")); // НОВАЯ ВКЛАДКА
        tabbedPane.addTab("Учет", createTablePanel(tableAccounting, "Учет производства"));

        JPanel buttonPanel = new JPanel();
        JButton refreshButton = new JButton("Обновить данные");
        JButton exitButton = new JButton("Выход");

        refreshButton.addActionListener(e -> loadAllData());
        exitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(refreshButton);
        buttonPanel.add(exitButton);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(mainPanel);

        loadAllData();
    }

    private JPanel createTablePanel(JTable table, String title) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private void loadAllData() {
        loadWorkshops();
        loadEmployees();
        loadRawMaterials();
        loadProducts();
        loadConsumption();
        loadAccounting();
    }

    private void loadWorkshops() {
        цехDAO dao = new цехDAO();
        List<цех> list = dao.getAll();
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Название цеха");
        model.addColumn("Тип продукции");
        for (цех w : list) {
            model.addRow(new Object[]{ w.getId_цеха(), w.getНазвание(), w.getТип_продукции() });
        }
        tableWorkshops.setModel(model);
    }

    private void loadEmployees() {
        сотрудникDAO dao = new сотрудникDAO();
        List<сотрудник> list = dao.getAll();
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Должность");
        model.addColumn("Цех");
        model.addColumn("Фамилия");
        model.addColumn("Имя");
        model.addColumn("Отчество");
        model.addColumn("Телефон");
        for (сотрудник e : list) {
            model.addRow(new Object[]{ e.getId_сотрудника(), e.getId_должности(), e.getId_цеха(),
                    e.getФамилия(), e.getИмя(), e.getОтчество(), e.getТелефон() });
        }
        tableEmployees.setModel(model);
    }

    private void loadRawMaterials() {
        сырьеDAO dao = new сырьеDAO();
        List<сырье> list = dao.getAll();
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Наименование");
        model.addColumn("Вес");
        model.addColumn("Цена");
        for (сырье r : list) {
            model.addRow(new Object[]{ r.getId_сырья(), r.getНазвание(), r.getВес(), r.getЦена() });
        }
        tableRawMaterials.setModel(model);
    }

    private void loadProducts() {
        продукцияDAO dao = new продукцияDAO();
        List<продукция> list = dao.getAll();
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Вес");
        model.addColumn("Название");
        model.addColumn("Цена");
        for (продукция p : list) {
            model.addRow(new Object[]{ p.getId_продукции(), p.getВес(), p.getНазвание(), p.getЦена() });
        }
        tableProducts.setModel(model);
    }

    private void loadConsumption() {
        РасходСырьяDAO dao = new РасходСырьяDAO();
        List<Object[]> list = dao.getAll();
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Сырье");
        model.addColumn("Норма расхода");
        model.addColumn("Количество");
        model.addColumn("Брак");
        for (Object[] row : list) {
        	model.addRow(row);
        }
        tableConsumption.setModel(model);
    }

    private void loadAccounting() {
        учетDAO dao = new учетDAO();
        List<Object[]> list = dao.getAll();
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Продукция");
        model.addColumn("Цех");
        model.addColumn("Качество");
        model.addColumn("Дата");
        model.addColumn("Стоимость");
        model.addColumn("Остаток");
        for (Object[] row : list) {
            model.addRow(row);
        }
        tableAccounting.setModel(model);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainWindow().setVisible(true));
    }
}