package org.javaturk.unittest.ch04;


import java.io.IOException;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ExceptionAssertionExample {

	@Test
	public void test1() {
		// assertThatCode returns AbstractThrowableAssert
		assertThatCode(() -> { throw new Exception("Exceptioonn!"); });
		assertThatCode(() -> { throw new Exception("Exceptioonn!"); }).hasMessage("Exceptioonn!");
		assertThatCode(() -> { throw new Exception("Exceptioonn!"); }).hasMessageContaining("!");
		assertThatCode(() -> { throw new Exception("Exceptioonn!"); }).hasNoCause();
		assertThatCode(() -> { throw new Exception("Exceptioonn!", new IOException()); }).hasRootCause(new IOException());
	}

	@Test
	public void test2() {
		// assertThatThrownBy returns AbstractThrowableAssert
		// The same as assertThatCode
		assertThatThrownBy(() -> { throw new Exception("Exceptioonn!"); }).hasMessage("Exceptioonn!");
		// The same as assertThatCode except that it receives a description
		assertThatThrownBy(() -> { throw new Exception("Exceptioonn!"); }, "Throwing an exception!").hasMessage("Exceptioonn!");
		assertThatThrownBy(() -> { throw new Exception("Exceptioonn!"); }).hasNoCause();
		assertThatThrownBy(() -> { throw new Exception("Exceptioonn!", new IOException()); }).hasRootCause(new IOException());
	}

	@Test
	public void test3() {
		// assertThatCode returns AbstractThrowableAssert
		assertThatCode(() -> { System.out.println("Hi :)"); }).doesNotThrowAnyException();

		// assertThatNoException returns NotThrownAssert
		assertThatNoException().isThrownBy(() -> System.out.println("Hi :)"));
	}

	@Test
	public void test4() throws InterruptedException {
		Throwable thrown1 = catchThrowable(() -> { throw new Exception("Exceptioonn!"); });
		assertThat(thrown1).hasMessageContaining("Exceptioo");
	}

	@Test
	public void test5() throws InterruptedException {
		TextException textException = assertThrows(TextException.class,
				() -> { throw new TextException("boom!", 1, 5); });
		// assertions succeed
		assertThat(textException).hasMessage("boom!");
		assertThat(textException.line).isEqualTo(1);
		assertThat(textException.column).isEqualTo(5);

		// succeeds as the code does not throw any exception
		assertThatCode(() -> {}).doesNotThrowAnyException();

		// fails as TextException is not a RuntimeException
//		catchThrowableOfType(() -> { throw new TextException("boom!", 1, 5); }, RuntimeException.class);
	}
	
	@Test
	public void test6() throws InterruptedException {
		assertThatIOException().isThrownBy(() -> { throw new IOException("Problem!"); }).withMessage("%s!", "Problem");
	}
}

class TextException extends Exception {
	int line;
	int column;

	public TextException(String msg, int line, int column) {
		super(msg);
		this.line = line;
		this.column = column;
	}
}
