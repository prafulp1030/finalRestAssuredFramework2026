package constant;

public interface SchemaPath {

	public final static String BASE_SCHEMA = System.getProperty("user.dir") + "//src//test//resources//schema//";

	public final static String EMPOYEE_POST_PUT_GET_SCHEMA = BASE_SCHEMA + "EmployeeSchema.json";

	public final static String EMPOYEE_GET_ALL_SCHEMA = BASE_SCHEMA + "EmployeeListSchema.json";

}
