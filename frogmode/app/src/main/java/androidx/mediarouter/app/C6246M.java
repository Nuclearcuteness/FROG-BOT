package androidx.mediarouter.app;

import android.widget.SeekBar;
import p436y3.C12066A;

/* renamed from: androidx.mediarouter.app.M */
/* loaded from: classes3.dex */
public final class C6246M implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: a */
    public final /* synthetic */ DialogC6247N f25028a;

    public C6246M(DialogC6247N dialogC6247N) {
        this.f25028a = dialogC6247N;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i8, boolean z8) {
        if (z8) {
            C12066A c12066a = (C12066A) seekBar.getTag();
            AbstractC6238E abstractC6238E = (AbstractC6238E) this.f25028a.f25048H.get(c12066a.f50909c);
            if (abstractC6238E != null) {
                abstractC6238E.m10617q(i8 == 0);
            }
            c12066a.m19233j(i8);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        DialogC6247N dialogC6247N = this.f25028a;
        if (dialogC6247N.f25049I != null) {
            dialogC6247N.f25044D.removeMessages(2);
        }
        dialogC6247N.f25049I = (C12066A) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.f25028a.f25044D.sendEmptyMessageDelayed(2, 500L);
    }
}
