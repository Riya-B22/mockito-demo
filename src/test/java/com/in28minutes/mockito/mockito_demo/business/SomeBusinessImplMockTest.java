package com.in28minutes.mockito.mockito_demo.business;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

class SomeBusinessImplMockTest {

	@Test
	void findGreatesFromAllTheData_Basic() {
		DataService ds = mock(DataService.class);

		when(ds.retrieveAllData()).thenReturn(new int[] {3,4,5});
		SomeBusinessImpl sbi=new SomeBusinessImpl(ds);
		int result = sbi.findTheGreatestFromAllData();
		assertEquals(5,result);
		
	}

	// additional test :
	@Test
	void findGreatesFromAllTheData_EmptyArray() {
		DataService ds = mock(DataService.class);

		when(ds.retrieveAllData()).thenReturn(new int[] {});
		SomeBusinessImpl sbi=new SomeBusinessImpl(ds);
		int result = sbi.findTheGreatestFromAllData();
		assertEquals(Integer.MIN_VALUE,result);
	}

}
