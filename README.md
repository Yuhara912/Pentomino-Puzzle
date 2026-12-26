# Pentomino-Puzzle

## STEP 1　探索した解をJavaで保存する

HTML表示の準備として、[PentominoSolver.solve()](main/java/pentomino/PentominoSolver.java) の戻り値を解の総数（`int`）から、発見順に並んだ解の一覧（`List<String>`）に変更しました。

### 解の形式と取り出し方

1つの解は、6列×10行の盤面を左上から行ごとに読み取った60文字の文字列です。各文字はそのマスを占めるピースの名前を表します。先頭の6文字が盤面の1行目です。

```java
List<String> solutions = PentominoSolver.solve();
int count = solutions.size();                // 解の総数
String first = solutions.get(0);             // 最初の解
String firstRow = first.substring(0, 6);     // 最初の解の1行目
```

### 重複判定と保存

- `registeredBoards`（`HashSet`）には、元の盤面と左右反転・上下反転・上下左右反転の盤面を登録し、重複判定に使います。
- `solutions`（`ArrayList`）には、重複判定を通過した元の盤面だけを追加します。

[Main.java](main/java/pentomino/Main.java) では `solutions.size()` から総数を取得します。探索手順とコンソールへの出力は従来どおりです。この段階では解をメモリ上に保持し、ファイルへの書き出しはSTEP 2で行います。

### 動作確認結果

JDK 25でコンパイルして実行し、6列×10行の盤面で **2,339件** の解を取得しました。すべての解が60文字で、反転を含む重複がないことを確認しました。

## STEP 2　解をJavaScriptファイルに出力する

[Main.java](main/java/pentomino/Main.java) で解の総数を表示した後、STEP 1で取得した一覧を新設の [PentominoHtmlWriter.java](main/java/pentomino/PentominoHtmlWriter.java) に渡します。

```java
PentominoHtmlWriter.write(solutions);
```

### 実行方法と出力先

JDK 25を使い、プロジェクトのルート（`src/main/java` があるディレクトリ）で次のコマンドを実行します。

```sh
javac --release 25 -d target/classes src/main/java/pentomino/*.java
java -cp target/classes pentomino.Main
```

出力先は実行時の作業ディレクトリを基準とした `target/web/solutions.js` です。`write()` は必要に応じてディレクトリを作成し、UTF-8でファイルを書き出します。既存のファイルは上書きされます。出力が完了すると、コンソールに絶対パスが表示されます。

### データ形式と検証結果

`solutions.js` は、1つの解を60文字の文字列として格納したJavaScript配列 `solutions` を定義します。`solutions[0]` で最初の解を、`solutions.length` で解の総数を取得できます。

生成したファイルをNode.jsで読み込み、全 **2,339件** がそれぞれ60文字で、盤面と並び順がコンソール出力に一致することを確認しました。

## STEP 3　HTMLとCSSで盤面を作成する

[index.html](main/resources/web/index.html) に解番号、盤面、「前へ」「次へ」ボタンを配置しました。この段階では、最初の解を60個の `div` 要素としてHTMLに直接記述しました。

[style.css](main/resources/web/style.css) では、CSS Gridでマスを6列×10行に並べています。各マスには共通のクラス `cell` とピース名のクラスを設定し、12種類のピースを色と文字で区別できるようにしました。例えば、Lピースの1マスは次のように表します。

```html
<div class="cell L">L</div>
```

[PentominoHtmlWriter.java](main/java/pentomino/PentominoHtmlWriter.java) に `copyWebFiles()` を追加し、Javaの実行時にHTMLとCSSを `target/web/` へコピーするようにしました。Chromeで盤面を確認し、全60マスがコンソールと `solutions.js` の最初の解に一致することを検証しました。

## STEP 4　JavaScriptで解を表示する

HTMLから固定の60マスと解番号・総数の固定値を削除しました。`index.html` は解の配列を定義する `solutions.js` を先に読み込み、続いて [script.js](main/resources/web/script.js) を実行します。`copyWebFiles()` のコピー対象にも `script.js` を追加しました。

### 盤面を切り替える仕組み

`displaySolution(index)` は `solutions[index]` の各文字からマスを作り、`board.replaceChildren()` で盤面全体を置き換えます。解番号には `index + 1`、総数には `solutions.length` を表示します。範囲外の値や整数以外を指定した場合、表示は変わりません。

### ブラウザで確認する方法

1. STEP 2のコマンドでコンパイルと実行を行い、`target/web/index.html` をChromeで開きます。初期表示は「解 1 / 2339」です。
2. Macでは `Command + Option + I` で開発者ツールを開き、Consoleタブを選びます。
3. 表示したい解に対応する行を1つずつ実行します。インデックスは0から始まります。

```javascript
displaySolution(0);                    // 最初の解
displaySolution(99);                   // 100番目の解
displaySolution(solutions.length - 1); // 最後の解
```

「前へ」「次へ」ボタンはSTEP 5で操作を実装するため、現在は無効です。HTML・CSS・JavaScriptを編集するときは、再実行時に上書きされる `target/web/` のコピーではなく、[src/main/resources/web/](main/resources/web/) の元ファイルを変更します。

### 動作確認結果

Chromeで全 **2,339件** を順に表示し、切り替え後も盤面が60マスで、各マスの文字とピースのクラスが元データに一致することを確認しました。
