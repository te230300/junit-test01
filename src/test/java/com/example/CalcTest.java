package com.example;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.assertj.core.api.Assertions.*;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll; 
import org.junit.jupiter.api.Test;
public class CalcTest {
     static Calc calc = null;
      @BeforeAll
       static void テスト前処理() {
         calc = new Calc();
     } 
      @Test
       void addテスト_正常() {
         assertEquals(calc.add(1, 3), 4);
          assertThat(calc.add(1, 3))
           .as("加算結果の確認")
           .isEqualTo(4);
       }
       @Test
       void テスト_正常sub() {
         assertEquals(calc.sub(4, 2), 2);
          assertThat(calc.sub(4, 2))
           .as("減算結果の確認")
           .isEqualTo(2);
       }
       @Test
       void テスト_正常div() {
         //assertEquals(calc.div(4, 2), 2);
          assertThat(calc.div(4, 2))
           .as("除算結果の確認")
           .isEqualTo(2);
       }
       @Test
       void テスト_例外div() {
          assertThatIOException() .isThrownBy(() -> { calc.div(4, 0); })
           
          .isInstanceOf(ArithmeticException.class)
          .withMessageContaining("/ by zero");
       }
       @Test
       void テスト_正常mult() {
         assertEquals(calc.mul(4, 2), 8);
          assertThat(calc.mul(4, 2))
           .as("乗算結果の確認")
           .isEqualTo(8);
       }
        @AfterAll static void テスト後処理() {
             calc = null;
       }
       
    }