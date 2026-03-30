package org.javaturk.unittest.ch04;


import java.io.IOException;

import org.junit.jupiter.api.Test;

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
		// From file:///Users/akin/Development/Java/Lib/AssertJ/assertj-core-3.20.2-javadoc.jar/org/assertj/core/api/Assertions.html#catchThrowable(org.assertj.core.api.ThrowableAssert.ThrowingCallable)
		TextException textException = catchThrowableOfType(() -> { throw new TextException("boom!", 1, 5); }, TextException.class);
		// assertions succeed
		assertThat(textException).hasMessage("boom!");
		assertThat(textException.line).isEqualTo(1);
		assertThat(textException.column).isEqualTo(5);

		// succeeds as catchThrowableOfType returns null when the code does not thrown any exceptions
		assertThat(catchThrowableOfType(() -> {}, Exception.class)).isNull();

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
