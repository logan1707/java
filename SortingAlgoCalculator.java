import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class SortingAlgoCalculator extends JFrame {
    private JComboBox<String> algorithmComboBox;
    private JTextArea inputTextArea, outputTextArea, stepsTextArea;
    private JButton sortButton;
    private String inputPlaceholder = "--------ENTER NUMBERS SEPERATED BY SPACE-------";

    public SortingAlgoCalculator() {
        setTitle("Algorithm Calculator");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        JTabbedPane tabbedPane = new JTabbedPane();
        JPanel inputOutputPanel = new JPanel(new BorderLayout());
        JPanel stepsPanel = new JPanel(new BorderLayout());
        JPanel topPanel = new JPanel(new FlowLayout());
        JLabel titleLabel = new JLabel("Sorting Algorithm Calculator");
        titleLabel.setFont(new Font("TIMES NEW ROMAN", Font.BOLD, 20));
        JLabel algorithmLabel = new JLabel("                Select Sorting Algorithm: ");
        algorithmComboBox = new JComboBox<>(
                new String[] { "Insertion Sort", "Selection Sort", "Merge Sort", "Heap Sort", "Quick Sort" });
        topPanel.add(titleLabel);
        topPanel.add(algorithmLabel);
        topPanel.add(algorithmComboBox);
        JPanel additionalTextPanel = new JPanel(new BorderLayout());
        JLabel additionalTextLabel = new JLabel(
                "       22BCS12477(ANSHUMAN)       22BCS12485(KUNAL)         22BCS12455(MANISH KUMAR)      22BCS12454(DHRUV)");
        additionalTextLabel.setFont(new Font("Times new Roman", Font.PLAIN, 15));
        additionalTextPanel.add(additionalTextLabel, BorderLayout.CENTER);
        add(additionalTextPanel, BorderLayout.SOUTH);
        inputOutputPanel.add(topPanel, BorderLayout.NORTH);
        inputTextArea = new JTextArea(inputPlaceholder, 10, 50);
        outputTextArea = new JTextArea(10, 50);
        JScrollPane inputScrollPane = new JScrollPane(inputTextArea);
        JScrollPane outputScrollPane = new JScrollPane(outputTextArea);
        inputTextArea.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (inputTextArea.getText().equals(inputPlaceholder)) {
                    inputTextArea.setText("");
                }
            }

            public void focusLost(FocusEvent e) {
                if (inputTextArea.getText().isEmpty()) {
                    inputTextArea.setText(inputPlaceholder);
                }
            }
        });
        JPanel centerPanel = new JPanel();
        centerPanel.add(inputScrollPane);
        centerPanel.add(outputScrollPane);
        inputOutputPanel.add(centerPanel, BorderLayout.CENTER);
        sortButton = new JButton("Sort");
        sortButton.setFont(new Font("Arial", Font.BOLD, 16));
        sortButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                sort();
            }
        });
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.add(sortButton);
        inputOutputPanel.add(bottomPanel, BorderLayout.SOUTH);
        tabbedPane.addTab("Input/Output", inputOutputPanel);
        stepsTextArea = new JTextArea(10, 50);
        JScrollPane stepsScrollPane = new JScrollPane(stepsTextArea);
        stepsPanel.add(stepsScrollPane, BorderLayout.CENTER);
        tabbedPane.addTab("Steps", stepsPanel);
        add(tabbedPane, BorderLayout.CENTER);
    }

    private void sort() {
        stepsTextArea.setText("");
        String input = inputTextArea.getText();
        if (input.equals(inputPlaceholder)) {
            JOptionPane.showMessageDialog(this, "Please enter numbers before sorting.");
            return;
        }
        String[] inputArray = input.split(" ");
        int[] numbers = new int[inputArray.length];
        for (int i = 0; i < inputArray.length; i++) {
            try {
                numbers[i] = Integer.parseInt(inputArray[i]);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid input. Please enter valid integers separated by spaces.");
                return;
            }
        }
        String selectedAlgorithm = (String) algorithmComboBox.getSelectedItem();
        switch (selectedAlgorithm) {
            case "Insertion Sort":
                insertionSort(numbers);
                break;
            case "Selection Sort":
                selectionSort(numbers);
                break;
            case "Merge Sort":
                mergeSort(numbers);
                break;
            case "Heap Sort":
                heapSort(numbers);
                break;
            case "Quick Sort":
                quickSort(numbers);
                break;
        }

        outputTextArea.setText("Sorted Array: " + Arrays.toString(numbers));
    }

    private void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
                appendSteps("Insertion Sort: " + Arrays.toString(arr));
            }
            arr[j + 1] = key;
        }
    }

    private void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
            appendSteps("Selection Sort: " + Arrays.toString(arr));
        }
    }

    private void mergeSort(int[] arr) {
        mergeSort(arr, 0, arr.length - 1);
    }

    private void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
            appendSteps("Merge Sort: " + Arrays.toString(arr));
        }
    }

    private void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int[] leftArr = new int[n1];
        int[] rightArr = new int[n2];

        for (int i = 0; i < n1; i++) {
            leftArr[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArr[j] = arr[mid + 1 + j];
        }
        int i = 0, j = 0;
        int k = left;
        while (i < n1 && j < n2) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }
    }

    private void heapSort(int[] arr) {
        int n = arr.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
        for (int i = n - 1; i >= 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
            appendSteps("Heap Sort: " + Arrays.toString(arr));
        }
    }

    private void heapify(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        if (largest != i) {
            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;

            heapify(arr, n, largest);
        }
    }

    private void quickSort(int[] arr) {
        quickSort(arr, 0, arr.length - 1);
    }

    private void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
            appendSteps("Quick Sort: " + Arrays.toString(arr));
        }
    }

    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    private void appendSteps(String steps) {
        stepsTextArea.append(steps + "\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SortingAlgoCalculator calculator = new SortingAlgoCalculator();
            calculator.setVisible(true);
        });
    }
}