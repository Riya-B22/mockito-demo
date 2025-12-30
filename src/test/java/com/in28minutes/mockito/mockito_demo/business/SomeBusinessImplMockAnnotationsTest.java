package com.in28minutes.mockito.mockito_demo.business;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class SomeBusinessImplMockAnnotationsTest {
	@Mock
	private DataService ds;

	@InjectMocks
	private SomeBusinessImpl sbi;

	@Test
	void findGreatesFromAllTheData_Basic() {

		when(ds.retrieveAllData()).thenReturn(new int[] { 3, 4, 5 });
		int result = sbi.findTheGreatestFromAllData();
		assertEquals(5, result);

	}

	// additional test :
	@Test
	void findGreatesFromAllTheData_EmptyArray() {

		when(ds.retrieveAllData()).thenReturn(new int[] {});
		int result = sbi.findTheGreatestFromAllData();
		assertEquals(Integer.MIN_VALUE, result);
	}

	// additional test :
	@Test
	void findGreatesFromAllTheData_SingleElementArray() {

		when(ds.retrieveAllData()).thenReturn(new int[] {35});
		int result = sbi.findTheGreatestFromAllData();
		assertEquals(35, result);
	}

}
