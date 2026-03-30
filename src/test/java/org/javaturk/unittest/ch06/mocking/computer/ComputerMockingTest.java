package org.javaturk.unittest.ch06.mocking.computer;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.when;

import org.javaturk.unittest.ch06.domain.computer.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class ComputerMockingTest {
	
	private Computer computer;
	
	@Mock
	private CPU cpu;
	
	@Mock
	private RAM ram;
	
	@Mock
	private HardDrive hd;
	
	@Mock
	private Display display;

	@BeforeEach
	public void setUp() throws Exception {
		MockitoAnnotations.openMocks(this);
		
		// Now train CPU, HardDrive and Display mocks
		doAnswer((i) -> {System.out.println("CPU has started."); return null;}).when(cpu).start();
		doAnswer((i) -> {System.out.println("HardDrive has started."); return null;}).when(hd).start();
		doAnswer((i) -> {System.out.println("Display has started."); return null;}).when(display).start();
		
		// Train RAM mock
		when(ram.loadOSKernelImage()).thenReturn(true);
		when(ram.loadOS()).thenReturn(true);
		
		doAnswer((i) -> {System.out.println("Drivers have been loaded."); return null;}).when(ram).loadDrivers();
		doAnswer((i) -> {System.out.println("Services have started."); return null;}).when(ram).startServices();
		computer = new Computer(cpu, ram, hd, display);
	}

	@Test
	public void testStart() {
		assertTrue(computer.start()); // JUnit way
		assertThat(computer.start()).isTrue();  // AssertJ way
	}
}
