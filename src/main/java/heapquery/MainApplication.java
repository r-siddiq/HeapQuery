package heapquery;

import heapquery.resource.Condition;
import heapquery.resource.EqCondition;
import heapquery.resource.SelectQuery;

public class MainApplication {
    public static void main(String[] args) {
        // Create a schema with ID as the primary key
        Schema schema = new Schema();
        schema.addKeyIntType("ID");
        schema.addVarCharType("name", 25);
        schema.addVarCharType("dept_name", 25);
        schema.addIntType("salary");

        // Create a table with the defined schema
        Table table = new Table(schema);

        // Insert tuples into the table
        table.insert(new Tuple(schema, 12121, "Kim", "Elect. Engr.", 65000));
        table.insert(new Tuple(schema, 19803, "Wisneski", "Comp. Sci.", 46000));
        table.insert(new Tuple(schema, 24734, "Bruns", "Comp. Sci.", 70000));
        table.insert(new Tuple(schema, 55552, "Scott", "Math", 80000));
        table.insert(new Tuple(schema, 12321, "Tao", "Comp. Sci.", 95000));

        // Print the table
        System.out.println("Initial table:");
        System.out.println(table);

        // Delete a tuple and print the table
        System.out.println("Delete 12121: " + table.delete(12121));
        System.out.println(table);

        // Attempt to delete the same tuple again
        System.out.println("Attempt to delete 12121 again: " + table.delete(12121));

        // Replace direct lookups with SelectQuery and Condition
        Condition condDept = new EqCondition("dept_name", "Comp. Sci.");
        SelectQuery queryDept = new SelectQuery(condDept);
        ITable resultDept = queryDept.eval(table);
        System.out.println("eval dept_name=Comp. Sci.");
        System.out.println(resultDept);

        Condition condID = new EqCondition("ID", 19803);
        SelectQuery queryID = new SelectQuery(condID);
        ITable resultID = queryID.eval(table);
        System.out.println("eval ID=19803");
        System.out.println(resultID);

        Condition condNoID = new EqCondition("ID", 19802);
        SelectQuery queryNoID = new SelectQuery(condNoID);
        ITable resultNoID = queryNoID.eval(table);
        System.out.println("eval ID=19802");
        System.out.println(resultNoID);
    }
}
