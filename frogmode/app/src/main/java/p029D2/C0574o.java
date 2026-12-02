package p029D2;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import p301i6.AbstractC8350l0;

/* renamed from: D2.o */
/* loaded from: classes3.dex */
public final class C0574o implements Spatializer$OnSpatializerStateChangedListener {

    /* renamed from: a */
    public final /* synthetic */ C0580u f2047a;

    public C0574o(C0580u c0580u) {
        this.f2047a = c0580u;
    }

    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z8) {
        C0580u c0580u = this.f2047a;
        AbstractC8350l0 abstractC8350l0 = C0580u.f2083k;
        c0580u.m1428m();
    }

    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z8) {
        C0580u c0580u = this.f2047a;
        AbstractC8350l0 abstractC8350l0 = C0580u.f2083k;
        c0580u.m1428m();
    }
}
