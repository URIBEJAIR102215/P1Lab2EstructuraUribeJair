package modelUribe;

	public class StackNodeUribe<T> {
	    public T data;
	    public StackNodeUribe<T> next;

	    public StackNodeUribe(T data) {
	        this.data = data;
	        this.next = null;
	    }
	}
