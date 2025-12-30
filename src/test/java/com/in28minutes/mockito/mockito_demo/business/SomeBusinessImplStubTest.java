package com.in28minutes.mockito.mockito_demo.business;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SomeBusinessImplStubTest {

	@Test
	void findGreatesFromAllTheData_Basic() {
		DataServiceStub dss=new DataServiceStub();
		
		SomeBusinessImpl sbi=new SomeBusinessImpl(dss);
		int res=sbi.findTheGreatestFromAllData();
		assertEquals(22,res);
	}
	
	// additional test :
	@Test
	void findGreatesFromAllTheData_EmptyArray() {
		DataServiceStub2 dss=new DataServiceStub2();
		
		SomeBusinessImpl sbi=new SomeBusinessImpl(dss);
		int res=sbi.findTheGreatestFromAllData();
		assertEquals(Integer.MIN_VALUE,res);
	}

}
class DataServiceStub implements DataService{

	@Override
	public int[] retrieveAllData() {
		// TODO Auto-generated method stub
		return new int[] {15,5,22,1};
	}
	
}
class DataServiceStub2 implements DataService{

	@Override
	public int[] retrieveAllData() {
		// TODO Auto-generated method stub
		return new int[] {};
	}
	
}