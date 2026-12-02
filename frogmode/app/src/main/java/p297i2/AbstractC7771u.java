package p297i2;

import android.media.AudioTrack;
import android.view.Display;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;

/* renamed from: i2.u */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC7771u {
    /* renamed from: f */
    public static /* synthetic */ AudioTrack.Builder m13402f() {
        return new AudioTrack.Builder();
    }

    /* renamed from: o */
    public static /* bridge */ /* synthetic */ Display.Mode m13411o(Object obj) {
        return (Display.Mode) obj;
    }

    /* renamed from: q */
    public static /* bridge */ /* synthetic */ ThemedSpinnerAdapter m13413q(SpinnerAdapter spinnerAdapter) {
        return (ThemedSpinnerAdapter) spinnerAdapter;
    }

    /* renamed from: z */
    public static /* bridge */ /* synthetic */ boolean m13422z(SpinnerAdapter spinnerAdapter) {
        return spinnerAdapter instanceof ThemedSpinnerAdapter;
    }
}
