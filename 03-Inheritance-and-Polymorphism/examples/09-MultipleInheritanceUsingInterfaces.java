interface Printable
{
    void print();
}

interface Exportable
{
    void export();
}

class Report implements Printable, Exportable
{
    @Override
    public void print()
    {
        System.out.println("Printing report");
    }

    @Override
    public void export()
    {
        System.out.println("Exporting report");
    }
}

class MultipleInheritanceUsingInterfaces
{
    public static void main(String[] args)
    {
        Report report = new Report();
        Printable printable = report;
        Exportable exportable = report;

        printable.print();
        exportable.export();
    }
}
