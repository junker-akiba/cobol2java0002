       IDENTIFICATION DIVISION.
       PROGRAM-ID. COBOL-NUMERIC.

       ENVIRONMENT DIVISION.
       CONFIGURATION SECTION.

       DATA DIVISION.
       WORKING-STORAGE SECTION.
       01  WRK-ARG-COUNT    PIC 9(4) BINARY.
       01  WRK-ARG-OPERATE  PIC X(3).
       01  WRK-ARG-NUMERIC1 PIC X(32).
       01  WRK-ARG-NUMERIC2 PIC X(32).
       01  WRK-NUMERIC1     PIC S9(32).
       01  WRK-NUMERIC2     PIC S9(32).
       01  WRK-RESULT       PIC S9(32).
       01  WRK-REMAINDER    PIC S9(32).
       01  W1    PIC S9(32).
       01  W2    PIC S9(32).
       01  W3    PIC S9(32).

       PROCEDURE DIVISION.
       MAIN-LOGIC.
           COMPUTE W1 = 1234
           COMPUTE W2 = 4321
           IF NOT ( W1 > 1234 ) AND NOT ( W2 > 1234 )
               DISPLAY "01B NG"
           ELSE
               DISPLAY "01B OK"
           END-IF.

           IF NOT W1 > 1234
               DISPLAY "01A OK"
           ELSE
               DISPLAY "01A NG"
           END-IF.


           IF ( W1 > 1234 ) AND ( ( W2 > 1234 ) OR ( W1 >= 1234 ) )
               DISPLAY "01 NG"
           ELSE
               DISPLAY "01 OK"
           END-IF.

           IF W1 > 1234 AND ( W2 > 1234 OR W1 >= 1234 )
               DISPLAY "01 NG"
           ELSE
               DISPLAY "01 OK"
           END-IF.

           IF W1 > 1234 OR W2 > 1234 AND W1 >= 1234
               DISPLAY "02 OK"
           ELSE
               DISPLAY "02 NG"
           END-IF.

           IF W1 > 1234 AND W2 > 1234 AND W1 >= 1234
               DISPLAY "03 NG"
           ELSE
               DISPLAY "03 OK"
           END-IF.
           IF W1 > 1234 OR W2 > 1234 AND W1 >= 1234
               DISPLAY "04 OK"
           ELSE
               DISPLAY "04 NG"
           END-IF.
           IF W1 > 1234 AND W2 > 1234 OR W1 >= 1234
               DISPLAY "05 OK"
           ELSE
               DISPLAY "05 NG"
           END-IF.
           IF W1 > 1234 AND ( W2 > 1234 OR W1 >= 1234 )
               DISPLAY "06 NG"
           ELSE
               DISPLAY "06 OK"
           END-IF.


           IF W1 > 1234 AND W2 > 1234
               DISPLAY "NG WRK-NUMERIC1 > 1234"
           ELSE
               DISPLAY "OK WRK-NUMERIC1 > 1234"
           END-IF.
           IF W1 > 1234 AND W2 > 1234
               DISPLAY "NG WRK-NUMERIC1 > 1234"
           ELSE
               DISPLAY "OK WRK-NUMERIC1 > 1234"
           END-IF.



           COMPUTE WRK-NUMERIC1 = 1234
           COMPUTE WRK-NUMERIC2 = 4321
           IF WRK-NUMERIC1 > 1234
               DISPLAY "NG WRK-NUMERIC1 > 1234"
           ELSE
               DISPLAY "OK WRK-NUMERIC1 > 1234"
           END-IF.
           IF WRK-NUMERIC1 < 1234
               DISPLAY "NG WRK-NUMERIC1 < 1234"
           ELSE
               DISPLAY "OK WRK-NUMERIC1 < 1234"
           END-IF.
           IF WRK-NUMERIC1 >= 1234
               DISPLAY "OK WRK-NUMERIC1 >= 1234"
           ELSE
               DISPLAY "NG WRK-NUMERIC1 >= 1234"
           END-IF.
           IF WRK-NUMERIC1 <= 1234
               DISPLAY "OK WRK-NUMERIC1 <= 1234"
           ELSE
               DISPLAY "NG WRK-NUMERIC1 <= 1234"
           END-IF.
           IF WRK-NUMERIC1 = 1234
               DISPLAY "OK WRK-NUMERIC1 = 1234"
           ELSE
               DISPLAY "NG WRK-NUMERIC1 = 1234"
           END-IF.
           IF WRK-NUMERIC1 NOT = 1234
               DISPLAY "NG WRK-NUMERIC1 NOT = 1234"
           ELSE
               DISPLAY "OK WRK-NUMERIC1 NOT = 1234"
           END-IF.
           COMPUTE WRK-RESULT = ( WRK-NUMERIC1 + WRK-NUMERIC2 ) + 
                             ( ( WRK-NUMERIC1 + 3000 ) + 2000 )
           DISPLAY "WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = ( WRK-NUMERIC1 * WRK-NUMERIC2 ) +
                             ( ( WRK-NUMERIC1 + 3000 ) / 2000 )
           DISPLAY "WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = ( WRK-NUMERIC1 + WRK-NUMERIC2 ) *
                             ( ( WRK-NUMERIC1 * 3000 ) / 2000 )
           DISPLAY "WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = ( WRK-NUMERIC1 + WRK-NUMERIC2 ) *
                             ( ( WRK-NUMERIC1 + 3000 ) / 2000 )
           DISPLAY "WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = 2000 + 
                     ( FUNCTION NUMVAL(WRK-ARG-NUMERIC1) + 10000 )
           DISPLAY "WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = 
                       FUNCTION NUMVAL(WRK-ARG-NUMERIC1) + 10000
           DISPLAY "WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = WRK-NUMERIC1 ** 3
           DISPLAY "POWER WRK-RESULT: " WRK-RESULT


           COMPUTE WRK-NUMERIC1 = 123
           COMPUTE WRK-NUMERIC2 = 12
           COMPUTE WRK-RESULT = WRK-NUMERIC1 + WRK-NUMERIC2 ** 3
           DISPLAY "01 POWER WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = WRK-NUMERIC1 - WRK-NUMERIC2 ** 3
           DISPLAY "02 POWER WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = WRK-NUMERIC1 * WRK-NUMERIC2 ** 3
           DISPLAY "03 POWER WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = WRK-NUMERIC1 / WRK-NUMERIC2 ** 3
           DISPLAY "04 POWER WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = ( WRK-NUMERIC1 + WRK-NUMERIC2 ) ** 3
           DISPLAY "05 POWER WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = ( WRK-NUMERIC1 - WRK-NUMERIC2 ) ** 3
           DISPLAY "06 POWER WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = ( WRK-NUMERIC1 * WRK-NUMERIC2 ) ** 3
           DISPLAY "07 POWER WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = ( WRK-NUMERIC1 / WRK-NUMERIC2 ) ** 3
           DISPLAY "08 POWER WRK-RESULT: " WRK-RESULT

           COMPUTE WRK-RESULT = WRK-NUMERIC1 + WRK-NUMERIC2 * 3
           DISPLAY "01 MUL WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = WRK-NUMERIC1 - WRK-NUMERIC2 * 3
           DISPLAY "02 MUL WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = WRK-NUMERIC1 * WRK-NUMERIC2 * 3
           DISPLAY "03 MUL WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = WRK-NUMERIC1 / WRK-NUMERIC2 * 3
           DISPLAY "04 MUL WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = ( WRK-NUMERIC1 + WRK-NUMERIC2 ) * 3
           DISPLAY "05 MUL WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = ( WRK-NUMERIC1 - WRK-NUMERIC2 ) * 3
           DISPLAY "06 MUL WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = ( WRK-NUMERIC1 * WRK-NUMERIC2 ) * 3
           DISPLAY "07 MUL WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = ( WRK-NUMERIC1 / WRK-NUMERIC2 ) * 3
           DISPLAY "08 MUL WRK-RESULT: " WRK-RESULT

           COMPUTE WRK-RESULT = WRK-NUMERIC1 + WRK-NUMERIC2 / 3
           DISPLAY "01 DIV WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = WRK-NUMERIC1 - WRK-NUMERIC2 / 3
           DISPLAY "02 DIV WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = WRK-NUMERIC1 * WRK-NUMERIC2 / 3
           DISPLAY "03 DIV WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = WRK-NUMERIC1 / WRK-NUMERIC2 / 3
           DISPLAY "04 DIV WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = ( WRK-NUMERIC1 + WRK-NUMERIC2 ) / 3
           DISPLAY "05 DIV WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = ( WRK-NUMERIC1 - WRK-NUMERIC2 ) / 3
           DISPLAY "06 DIV WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = ( WRK-NUMERIC1 * WRK-NUMERIC2 ) / 3
           DISPLAY "07 DIV WRK-RESULT: " WRK-RESULT
           COMPUTE WRK-RESULT = ( WRK-NUMERIC1 / WRK-NUMERIC2 ) / 3
           DISPLAY "08 DIV WRK-RESULT: " WRK-RESULT


           STOP RUN.
