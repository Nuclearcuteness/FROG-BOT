package androidx.mediarouter.app;

import android.widget.SeekBar;
import p436y3.C12066A;

/* renamed from: androidx.mediarouter.app.q */
/* loaded from: classes3.dex */
public final class C6267q implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: a */
    public final RunnableC6258h f25170a = new RunnableC6258h(1, this);

    /* renamed from: b */
    public final /* synthetic */ DialogC6269s f25171b;

    public C6267q(DialogC6269s dialogC6269s) {
        this.f25171b = dialogC6269s;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i8, boolean z8) {
        if (z8) {
            C12066A c12066a = (C12066A) seekBar.getTag();
            int i9 = DialogC6269s.f25174B0;
            c12066a.m19233j(i8);
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        DialogC6269s dialogC6269s = this.f25171b;
        if (dialogC6269s.f25200Y != null) {
            dialogC6269s.f25198W.removeCallbacks(this.f25170a);
        }
        dialogC6269s.f25200Y = (C12066A) seekBar.getTag();
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        this.f25171b.f25198W.postDelayed(this.f25170a, 500L);
    }
}
