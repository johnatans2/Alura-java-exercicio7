public class TabuadaMultiplicacao implements Tabuada{
	@Override
	public void mostrarTabuada(int numero){
		for(int iterador=1;iterador<=10;iterador++){
			System.out.println(iterador+" x "+numero+" = "+(iterador*numero));
		}
	}
}