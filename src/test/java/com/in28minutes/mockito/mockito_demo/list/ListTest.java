package com.in28minutes.mockito.mockito_demo.list;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ListTest {
	@Mock
	private List ls;

	@Test
	void test_ListSizeMethod() {
		when(ls.size()).thenReturn(5);

		assertEquals(5, ls.size());

	}

	@Test
	void test_MutlipleReturns() {
		when(ls.size()).thenReturn(5).thenReturn(3);

		assertEquals(5, ls.size());
		assertEquals(3, ls.size());
		assertEquals(3, ls.size());
	}

	@Test
	void test_specificParameters() {
		when(ls.get(0)).thenReturn('a').thenReturn("Something");

		assertEquals('a', ls.get(0));
		assertEquals("Something", ls.get(0));
		assertEquals("Something", ls.get(0));
		assertEquals(null, ls.get(1));
	}
	@Test
	void test_genericParameters() {
		when(ls.get(Mockito.anyInt())).thenReturn("Something");

		assertEquals("Something", ls.get(5));
		assertEquals("Something", ls.get(21));
	}

}
