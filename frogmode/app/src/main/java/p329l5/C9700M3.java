package p329l5;

import android.content.Context;
import p041E6.C0900B;
import p091K4.C2619t3;
import p093K6.InterfaceC2717d;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p248c5.AbstractC6537b;
import p320k5.C9462y6;
import p340m7.C10207e;

/* renamed from: l5.M3 */
/* loaded from: classes3.dex */
public final class C9700M3 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ Context f40978m;

    /* renamed from: n */
    public final /* synthetic */ C9462y6 f40979n;

    /* renamed from: o */
    public final /* synthetic */ C10207e f40980o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f40981p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f40982q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f40983r;

    public C9700M3(Context context, C9462y6 c9462y6, C10207e c10207e, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3) {
        this.f40978m = context;
        this.f40979n = c9462y6;
        this.f40980o = c10207e;
        this.f40981p = interfaceC5122Z;
        this.f40982q = interfaceC5122Z2;
        this.f40983r = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        AbstractC6537b.m11509n(this.f40980o, this.f40981p, this.f40982q, this.f40983r, "Could not retry this download.", new C2619t3(this.f40978m, this.f40979n, (InterfaceC2717d) null, 7));
        return C0900B.f3255a;
    }
}
