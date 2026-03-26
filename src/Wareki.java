import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class Wareki extends JFrame {

	private static final long serialVersionUID = 1L;

	// メインの実行 (実際にはここからの命令で描画～稼働する)
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {	// いざ実行する際、キューに内容を登録
			public void run() {
				try {
					Wareki frame = new Wareki();	// 自分自身を実体化
					frame.setVisible(true);	// 見た目を存在させる
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	// コンストラクタ
	public Wareki() {
		// 辞書データ(wareki.csv)の読み込み
		Map<String,String> warekiMap = new HashMap<>();
		try(BufferedReader br = new BufferedReader(new FileReader("wareki.csv"))) {
			String line;	// 読み込んだ文字列を格納用
			while((line = br.readLine()) != null) {
				String[] data = line.split(",");
				if(data.length == 2) {	// ちゃんと2個そろっている
					warekiMap.put(data[0].trim(), data[1].trim());
				}
			}
		} catch(IOException e) {
			e.printStackTrace();
		}
		
		// 根本的なウインドウ枠の設定
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);	// クローズした後はプログラムが完全に終了
		setBounds(100, 100, 398, 91);	// 画面(ディスプレイ)に対して左・上・幅・高さ
		JPanel contentPane = new JPanel();	// 各オブジェクトを格納する土台の実体化
		//contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));	// 見えない縁(padding) ※絶対座標において
		setContentPane(contentPane);	// 事前に設定した土台を正式にセットアップ
		contentPane.setLayout(null);	// 自動整列機能をOFFであると明示
		
		// JTextFieldを追加したときに生成されたコード
		JTextField seirekiInput = new JTextField();
		seirekiInput.setHorizontalAlignment(SwingConstants.CENTER);	// プロパティで触った部分の繁栄「
		seirekiInput.setBounds(14, 11, 106, 31);	// 土台の中でも位置取り 左・上・幅・高さ
		contentPane.add(seirekiInput);	// 設定した内容で土台にセッティング
		//seirekiInput.setColumns(10);	// 大体何文字くらいの大きさにするか
		
		// JButtonを追加したときに生成されたコード
		JButton changeButton = new JButton("変換");
		changeButton.setBounds(134, 10, 61, 32);	// 土台の中での位置取り 左・上・幅・高さ
		contentPane.add(changeButton);	// 設定した内容で土台にセッティング
		
		// JLabelを追加したときに生成されたコード
		JLabel warekiLabel = new JLabel("和暦");
		warekiLabel.setHorizontalAlignment(SwingConstants.CENTER);	// プロパティで触った部分の反映
		warekiLabel.setBounds(209, 14, 161, 28);	// 土台の中での位置取り 左・上・幅・高さ
		contentPane.add(warekiLabel);	// 設定した内容で土台にセッティング

		// 変換ボタンをクリックした時のイベント
		changeButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// ① テキストフィールドの値を読み取る
				String input = seirekiInput.getText();	// テキストフィールドの値を取得
				// ② ①の内容をキーにwarekiMapと照合して値を得る
				String result = warekiMap.get(input);	// 引数をキーに対応する値を取得
				// ③ ラベルに②の結果を貼り付ける
				if(result != null) {
					warekiLabel.setText(result);
				} else {
					warekiLabel.setText("データが見つかりません");
				}
			}
		});
	}

}
