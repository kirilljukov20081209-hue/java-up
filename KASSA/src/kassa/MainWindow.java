package kassa;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
public class MainWindow extends JFrame {
	private JTabbedPane tabbedPane;

    public MainWindow() {
        setTitle("Система управления кассовыми операциями");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        tabbedPane = new JTabbedPane();

                tabbedPane.addTab("Типы операций", createOperationTypesPanel());
        tabbedPane.addTab("Статьи", createArticlesPanel());
        tabbedPane.addTab("Контрагенты", createCounterpartiesPanel());
        tabbedPane.addTab("Кассовые операции", createCashOperationsPanel());

        add(tabbedPane, BorderLayout.CENTER);
    }

        private JPanel createOperationTypesPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] columns = {"ID типа", "Название"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        JButton btnRefresh = new JButton("Обновить данные");
        btnRefresh.addActionListener(e -> {
            model.setRowCount(0);
            List<OperationType> list = new OperationTypeDAO().getAllTypes();
            for (OperationType ot : list) {
                model.addRow(new Object[]{ot.getIdType(), ot.getName()});
            }
        });

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnRefresh, BorderLayout.SOUTH);
        return panel;
    }

        private JPanel createArticlesPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] columns = {"ID статьи", "Название", "ID типа"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        JButton btnRefresh = new JButton("Обновить данные");
        btnRefresh.addActionListener(e -> {
            model.setRowCount(0);
            List<Article> list = new ArticleDAO().getAllArticles();
            for (Article a : list) {
                model.addRow(new Object[]{a.getIdArticle(), a.getName(), a.getIdType()});
            }
        });

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnRefresh, BorderLayout.SOUTH);
        return panel;
    }

        private JPanel createCounterpartiesPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] columns = {"ID контрагента", "Наименование", "ИНН"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        JButton btnRefresh = new JButton("Обновить данные");
        btnRefresh.addActionListener(e -> {
            model.setRowCount(0);
            List<Counterparty> list = new CounterpartyDAO().getAllCounterparties();
            for (Counterparty c : list) {
                model.addRow(new Object[]{c.getIdCounterparty(), c.getName(), c.getInn()});
            }
        });

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnRefresh, BorderLayout.SOUTH);
        return panel;
    }

        private JPanel createCashOperationsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] columns = {"ID операции", "Сумма", "Дата", "Статья", "Тип", "Контрагент"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        JButton btnRefresh = new JButton("Обновить данные");
        btnRefresh.addActionListener(e -> {
            model.setRowCount(0);
            List<CashOperation> list = new CashOperationDAO().getAllOperations();
            for (CashOperation co : list) {
                model.addRow(new Object[]{
                        co.getIdOperation(),
                        co.getAmount(),
                        co.getDate(),
                        co.getArticleName(),
                        co.getTypeName(),
                        co.getCounterpartyName()
                });
            }
        });

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnRefresh, BorderLayout.SOUTH);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainWindow().setVisible(true));
    }
}
