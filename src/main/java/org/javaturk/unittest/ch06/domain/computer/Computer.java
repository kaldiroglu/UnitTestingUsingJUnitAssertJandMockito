package org.javaturk.unittest.ch06.domain.computer;

public class Computer {
	private CPU cpu;
	private RAM ram;
	private HardDrive hd;
	private Display display;

	public Computer() {
		cpu = new CPU();
		ram = new RAM();
		hd = new HardDrive();
		display = new Display();
	}
	
	public Computer(CPU cpu, RAM ram, HardDrive hd, Display display) {
		this.cpu = cpu;
		this.ram = ram;
		this.hd = hd;
		this.display = display;
	}

	public boolean start() {
		boolean started = false;
		cpu.start();
		hd.start();
		
		boolean kernelLoaded = ram.loadOSKernelImage();
		while(!kernelLoaded){
			ram.fixIt();
			kernelLoaded = ram.loadOSKernelImage();
		}
		
		boolean osLoaded = ram.loadOS();
		while(!osLoaded){
			ram.fixIt();
			osLoaded = ram.loadOS();
		}
		
		ram.loadDrivers();
		ram.startServices();
		display.start();
		
		if(kernelLoaded & osLoaded)
			started = true;
		System.out.println("Computer has started.");
		return started;
	}
}
