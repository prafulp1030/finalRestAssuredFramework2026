package endpoints;

public interface EmployeeEndpoint {

	public final static String CREATE_EMPLOYEE = "/employees";

	public final static String GET_ALL_EMPLOYEE = "/employees";

	public final static String GET_EMPLOYEE_AS_PER_ID = "/employees/{id}";

	public final static String UPDATE_EMPLOYEE_AS_PER_ID = "/employees/{id}";

	public final static String DELETE_EMPLOYEE_AS_PER_ID = "/employees/{id}";

}
