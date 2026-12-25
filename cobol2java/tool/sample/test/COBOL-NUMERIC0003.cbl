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
       01  C1    PIC S9(32) VALUE 1234.
       01  C2    PIC S9(32) VALUE -1234.
       01  C3    PIC S9(32) VALUE +1234.

       01  S1    PIC X(10) VALUE "ABCDEFGHIJ".
       01  S2    PIC X(10) VALUE "abcdefghij".
       01  S3    PIC X(10) VALUE "1234567890".

       01  M1    PIC -----9.
       01  M2    PIC ZZZZZ9.
       01  M3    PIC --,--9.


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

           DISPLAY "10 C1: " C1
           DISPLAY "11 C2: " C2
           DISPLAY "12 C3: " C3

           DISPLAY "13 S1: " S1
           DISPLAY "14 S2: " S2
           DISPLAY "15 S3: " S3

           COMPUTE W1 = FUNCTION NUMVAL(S3)
           DISPLAY "16 W1: " W1
           COMPUTE W2 = FUNCTION NUMVAL("12345")
           DISPLAY "17 W2: " W2
           COMPUTE W3 = FUNCTION NUMVAL("12345" & "123")
           DISPLAY "18 W3: " W3
           
           MOVE C1 TO M1
           DISPLAY "19 M1: " M1
           MOVE C2 TO M2
           DISPLAY "19 M2: " M2
           MOVE C3 TO M3
           DISPLAY "19 M3: " M3

           MOVE 2345 TO M1 M2 M3
           DISPLAY "20 M1 M2 M3: " M1 M2 M3

           STOP RUN.
