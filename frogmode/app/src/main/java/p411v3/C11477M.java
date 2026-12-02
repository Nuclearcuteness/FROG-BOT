package p411v3;

import android.media.metrics.LogSessionId;
import android.os.Handler;
import java.util.ArrayList;
import p020C2.InterfaceC0447g;
import p038E3.C0767b;
import p055G2.InterfaceC1211S;
import p279g2.InterfaceC7461s0;
import p279g2.InterfaceC7473y0;
import p297i2.InterfaceC7760j;
import p335m2.C10127h;
import p387s2.InterfaceC10874b;

/* renamed from: v3.M */
/* loaded from: classes3.dex */
public final class C11477M implements InterfaceC7473y0 {

    /* renamed from: a */
    public final C0767b f48745a = new C0767b(9);

    /* renamed from: b */
    public final boolean f48746b;

    /* renamed from: c */
    public final boolean f48747c;

    /* renamed from: d */
    public final C10127h f48748d;

    /* renamed from: e */
    public final int f48749e;

    /* renamed from: f */
    public final InterfaceC11494c f48750f;

    /* renamed from: g */
    public final LogSessionId f48751g;

    public C11477M(boolean z8, boolean z9, C10127h c10127h, int i8, InterfaceC11494c interfaceC11494c, LogSessionId logSessionId) {
        this.f48746b = z8;
        this.f48747c = z9;
        this.f48748d = c10127h;
        this.f48749e = i8;
        this.f48750f = interfaceC11494c;
        this.f48751g = logSessionId;
    }

    @Override // p279g2.InterfaceC7473y0
    /* renamed from: a */
    public final InterfaceC7461s0[] mo12944a(Handler handler, InterfaceC1211S interfaceC1211S, InterfaceC7760j interfaceC7760j, InterfaceC0447g interfaceC0447g, InterfaceC10874b interfaceC10874b) {
        ArrayList arrayList = new ArrayList();
        boolean z8 = this.f48746b;
        C10127h c10127h = this.f48748d;
        InterfaceC11494c interfaceC11494c = this.f48750f;
        if (!z8) {
            arrayList.add(new C11474J(c10127h, this.f48745a, interfaceC11494c, this.f48751g));
        }
        if (!this.f48747c) {
            arrayList.add(new C11476L(c10127h, this.f48749e, this.f48745a, interfaceC11494c, this.f48751g));
        }
        return (InterfaceC7461s0[]) arrayList.toArray(new InterfaceC7461s0[0]);
    }

    @Override // p279g2.InterfaceC7473y0
    /* renamed from: b */
    public final /* synthetic */ void mo12945b(InterfaceC7461s0 interfaceC7461s0) {
    }
}
