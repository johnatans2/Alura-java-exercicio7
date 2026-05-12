public class ConversorTemperaturaPadrao implements ConversorTemperatura{
	@Override
	public void celsiusParaFahrenheit(){
		System.out.println("Digite a temperatura em graus Celsius:");
		System.out.println("Esta temperatura em graus Fahrenheit é: "+(Input.input.nextDouble()*1.8+32));
	}
	
	@Override
	public void fahrenheitParaCelsius(){
		System.out.println("Digite a temperatura em graus Fahrenheit:");
		System.out.println("Esta temperatura em graus Celsius é: "+((Input.input.nextDouble()-32)/1.8));
	}
}