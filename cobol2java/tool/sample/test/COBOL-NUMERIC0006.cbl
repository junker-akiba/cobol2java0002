       IDENTIFICATION DIVISION.
       PROGRAM-ID. COBOL-NUMERIC.

       ENVIRONMENT DIVISION.
       CONFIGURATION SECTION.

       DATA DIVISION.
       WORKING-STORAGE SECTION.

       01 SRC-REC.
          05 ITEM-A PIC X(5) VALUE "AAAA".
          05 ITEM-B PIC X(5) VALUE "BBBB".
          05 SRC-ITEM-A PIC X(5) VALUE "CCCC".
          05 SRC-ITEM-B PIC X(5) VALUE "DDDD".

       01 DST-REC.
          05 ITEM-X PIC X(7) VALUE "xxxx".
          05 ITEM-A PIC X(7) VALUE "aaaa".
          05 ITEM-B PIC X(7) VALUE "bbbb".
          05 DST-ITEM-A PIC X(5) VALUE "aaAA".
          05 DST-ITEM-B PIC X(5) VALUE "bbBB".
          05 ITEM-C PIC X(5) VALUE "cccc".
          05 ITEM-D PIC X(5) VALUE "dddd".

       01 DST-INIT-REC.
          05 ITEM-X PIC X(7) VALUE "xxxx".
          05 ITEM-A PIC X(7) VALUE "aaaa".
          05 ITEM-B PIC X(7) VALUE "bbbb".
          05 DST-ITEM-A PIC X(5) VALUE "aaAA".
          05 DST-ITEM-B PIC X(5) VALUE "bbBB".
          05 ITEM-C PIC X(5) VALUE "cccc".
          05 ITEM-D PIC X(5) VALUE "dddd".

       01 SRC-REC3 OCCURS 3 TIMES.
          05 ITEM-A PIC X(5) VALUE "AAAA".
          05 ITEM-B PIC X(5) VALUE "BBBB".

       01 DST-REC3 OCCURS 3 TIMES.
          05 ITEM-A PIC X(5) VALUE "aaaa".
          05 ITEM-B PIC X(5) VALUE "bbbb".

       01 DST-INIT-REC3 OCCURS 3 TIMES.
          05 ITEM-A PIC X(5) VALUE "aaaa".
          05 ITEM-B PIC X(5) VALUE "bbbb".

       01 STR-DATA-A PIC X(7).
       01 STR-DATA-B PIC X(7) VALUE "AAAA".
       01 STR-DATA-C OCCURS 3 TIMES PIC X(7).
       01 STR-DATA-D OCCURS 3 TIMES PIC X(7) VALUE "AAAA".
       01 WK-DATA-A PIC 9(10).
       01 WK-DATA-B PIC 9(10).


       PROCEDURE DIVISION.
       MAIN-PROC.

       MOVE 1 TO WK-DATA-A
       PERFORM 10 TIMES
         MOVE 1 TO WK-DATA-B
         PERFORM 10 TIMES
           DISPLAY "PERFORM : " "  A=" WK-DATA-A "  B=" WK-DATA-B
           COMPUTE WK-DATA-B = WK-DATA-B + 1
         END-PERFORM
         COMPUTE WK-DATA-A = WK-DATA-A + 1
       END-PERFORM.




           STOP RUN.
