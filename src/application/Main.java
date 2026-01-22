
void main() {
    Locale.setDefault(Locale.US);
    File file = new File("C:\\MSI\\txt\\in.txt");
    Scanner sc = null;

    try {
        sc = new Scanner(file);
        while (sc.hasNextLine()){
            System.out.println(sc.nextLine());
        }
    }
    catch (FileNotFoundException e){
        System.out.println("Error opening file: " + e.getMessage());
    }
    finally {
        if (sc != null){
            sc.close();
        }
        System.out.println("Finally block executed!");
    }

    sc.close();
}
