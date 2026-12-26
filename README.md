COBOLをJAVAに変換  

概要  
自作のCOBOL型変数の四則演算ライブラリを検証する目的も兼ねて、  
COBOLプログタムをJAVAプログラムに変換するツールを作成した。  

使い方  
cobol2java 変換元COBOLファイルパス 変換後JAVAファイルパス  

構成  
ubuntu26.04で動作確認  
tool/bin/cobol2java 変換ツール本体  
tool/sample/data COBOLサンプルプログラム  
tool/sample/cobol_numeric 実行可能JARを生成するgradleプロジェクト  

更新  
・文字列/数値をPIC形式に編集出力(DISPLAY)  
・階層/配列データの数式解析(DISPLAY,COMPUTE,MOVE)  
・グループ項目のコピー処理(MOVE,CORRESPONDING)  
・回数によるループ処理(PERFORM)  

更新(v1.01_alpha)  
・COMPUTE文の数式展開(優先順位)の強化とIF文の複合条件文(優先順位)を実装。  
・JAVAの数式展開を整理して、シンプルなコード生成に改善した。  
・べき乗を追加。指数が整数の場合は誤差を無くし、因数分解して計算を高速化。  

課題  
・条件判定によるループ処理(PERFORM)  
・非CORRESPONDINGでの変数破壊を意図的に模倣する？  
・ファイル/データベースに関する機能  
・ローカル関数の定義と呼び出し  
・外部リンケージとモジュール分割  
・諸々な組み込み関数、文字列処理など  

課題(v1.01_alpha)  
・添付のサンプルが変換できた時点で整理。おいおい、改修を重ねる予定。  
・JAVAでは、COBOL型変数の数式展開が難しいので、KOTLIN変換も検討中。  
・入出力形式の変換処理が未実装。  
・階層的データ構造が未実装。  
