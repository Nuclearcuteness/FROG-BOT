package p396t3;

import android.app.PendingIntent;
import android.os.Build;
import android.os.Bundle;
import com.anilili.playback.PlaybackService;
import p026D.C0482E;
import p125O4.C3411l2;
import p129P.AbstractC3489c;
import p172U1.InterfaceC4684e0;
import p199X1.InterfaceC5621d;
import p225a2.C5885i;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p317k2.C8991t;
import p358p.C10463l;
import p403u3.C11272S;

/* renamed from: t3.o0 */
/* loaded from: classes3.dex */
public final class C11099o0 {

    /* renamed from: a */
    public final PlaybackService f47254a;

    /* renamed from: b */
    public final C3411l2 f47255b;

    /* renamed from: c */
    public final String f47256c;

    /* renamed from: d */
    public InterfaceC11105q0 f47257d;

    /* renamed from: e */
    public PendingIntent f47258e;

    /* renamed from: f */
    public final Bundle f47259f;

    /* renamed from: g */
    public final Bundle f47260g;

    /* renamed from: h */
    public InterfaceC5621d f47261h;

    /* renamed from: i */
    public final boolean f47262i;

    /* renamed from: j */
    public final C8354n0 f47263j;

    /* renamed from: k */
    public final C8354n0 f47264k;

    /* renamed from: l */
    public final C8354n0 f47265l;

    /* renamed from: m */
    public final boolean f47266m;

    public C11099o0(PlaybackService playbackService, C3411l2 c3411l2) {
        C10463l c10463l = new C10463l(9);
        this.f47254a = playbackService;
        this.f47255b = c3411l2;
        AbstractC3489c.m6489z(((InterfaceC4684e0) c3411l2.f11719n).mo5686T0());
        this.f47256c = "";
        this.f47257d = c10463l;
        this.f47259f = new Bundle();
        this.f47260g = new Bundle();
        C8316O c8316o = AbstractC8318Q.f35904n;
        C8354n0 c8354n0 = C8354n0.f35980q;
        this.f47263j = c8354n0;
        this.f47264k = c8354n0;
        this.f47262i = true;
        this.f47266m = true;
        this.f47265l = c8354n0;
    }

    /* renamed from: a */
    public final C11120v0 m18327a() {
        InterfaceC5621d interfaceC5621d = this.f47261h;
        PlaybackService playbackService = this.f47254a;
        if (interfaceC5621d == null) {
            this.f47261h = new C8991t(new C5885i(playbackService));
        }
        String str = this.f47256c;
        PendingIntent pendingIntent = this.f47258e;
        C8354n0 c8354n0 = this.f47263j;
        C8354n0 c8354n02 = this.f47264k;
        C8354n0 c8354n03 = this.f47265l;
        InterfaceC11105q0 interfaceC11105q0 = this.f47257d;
        InterfaceC5621d interfaceC5621d2 = this.f47261h;
        interfaceC5621d2.getClass();
        return new C11120v0(playbackService, str, this.f47255b, pendingIntent, c8354n0, c8354n02, c8354n03, interfaceC11105q0, this.f47259f, this.f47260g, interfaceC5621d2, this.f47262i, this.f47266m);
    }

    /* renamed from: b */
    public final void m18328b(C0482E c0482e) {
        this.f47261h = c0482e;
    }

    /* renamed from: c */
    public final void m18329c(C11272S c11272s) {
        this.f47257d = c11272s;
    }

    /* renamed from: d */
    public final void m18330d(PendingIntent pendingIntent) {
        boolean isActivity;
        if (Build.VERSION.SDK_INT >= 31) {
            isActivity = pendingIntent.isActivity();
            AbstractC3489c.m6489z(isActivity);
        }
        this.f47258e = pendingIntent;
    }
}
