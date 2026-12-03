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

課題  
・添付のサンプルが変換できた時点で整理。おいおい、改修を重ねる予定。  
・JAVAでは、COBOL型変数の数式展開が難しいので、KOTLIN変換も検討中。  
