/**
 * 敵２.
 */
public class KSpriteT02 extends KSpriteT00 implements KConstant {

	/**
	 * ビーム発射フラグ.
	 */
	private		int			beamY		= -1;

	/**
	 * ビーム発射位置.
	 */
	private		boolean		flgBeam		= false;

	/**
	 * コンストラクタ.
	 * @param panel KPanel
	 * @param pos 編隊ポジション
	 * @param storyParam ビーム発射位置
	 */
	public KSpriteT02(KPanel panel, int pos, String storyParam){

		super(panel);

		// X位置：編隊ポジションを設定
		intX = panel.getWidth() - (pos + 1) * (panel.getWidth() / 11);

		intY = -getHeight();

		// ビーム発射位置が設定されている場合、
		if(storyParam != null){
			// ビーム発射位置を保存
			beamY = Integer.parseInt(storyParam);
		}

	} // end KSpriteT02

	/**
	 * 実行.
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * <pre>
	 */
	public void run(){

		// 親クラスを実行する
		super.run();

		// 前進
		intY = intY + 4;

		// 画面の外に出た場合、
		if(intY > HEIGHT){
			// スプライトを消す
			super.removeSprite();
		}

		// ビームを発射する場合、
		if(!flgBeam && beamY != -1 && intY > beamY){

			// ビーム発射
			flgBeam = true;

			KSpriteT99 kSpriteT99 = new KSpriteT99(super.getKPanel(), this, 6);
			super.getKPanel().addSprite(LAYOUT_TEKI, kSpriteT99);

		} // end if  ビームを発射する場合

	} // end run

	/**
	 * 爆発.
	 */
	public void bomb(){

		((KCtrlSKK)panel.getKCtrl()).addScore(100);

		super.bomb();

	} // end bomb

}
