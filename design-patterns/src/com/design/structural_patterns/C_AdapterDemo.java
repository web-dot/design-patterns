package com.design.structural_patterns;

// Target Interface
interface CelciusSensor{
	double getTempCelcius();
}

// Adapter IS A Target
class FarenheitToCelciusAdapter implements CelciusSensor{
	// HAS A Adaptee
	LegacyFarenheitSensor legacySensor;
	
	public FarenheitToCelciusAdapter(LegacyFarenheitSensor LS) {
		this.legacySensor = LS;
	}
	@Override
	public double getTempCelcius() {
		double farenheit = this.legacySensor.readFarenheit();
		return (farenheit - 32) * 5.0/9.0;
	}
}

// Adaptee
class LegacyFarenheitSensor{
	public double readFarenheit() {
		return 98.6;
	}
}

// client
public class C_AdapterDemo {
	public static void main(String[] args) {
		// HAS A target
		CelciusSensor target = new FarenheitToCelciusAdapter(new LegacyFarenheitSensor());
		double tempCelcius = target.getTempCelcius();
		System.out.println(tempCelcius);
	}
}
