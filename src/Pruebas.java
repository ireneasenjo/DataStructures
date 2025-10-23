
public class Pruebas {

	public static void main(String[] args) {
		Node primero = new Node(7); //primero es referencia al objeto; el objeto es Node(7)
		Node segundo = new Node(3);
		primero.setNext(segundo);
		Node tercero = new Node(10);
		tercero.setNext(segundo);
		
		LinkedList= new LinkedList(primero);
		
		lista.getPrimero().getNext();
		 
		//solo puedo usar principio
		Node principio = primero;
		
		principio.getNext().getNext();

	}

}
