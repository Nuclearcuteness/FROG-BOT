package p184V4;

import android.content.Context;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p340m7.C10207e;

/* renamed from: V4.P */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4938P implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f19829m;

    /* renamed from: n */
    public final /* synthetic */ C10207e f19830n;

    /* renamed from: o */
    public final /* synthetic */ Context f19831o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f19832p;

    public /* synthetic */ C4938P(C10207e c10207e, Context context, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f19829m = i8;
        this.f19830n = c10207e;
        this.f19831o = context;
        this.f19832p = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f19829m) {
            case 0:
                AbstractC7635F.m13243x(this.f19830n, null, null, new C5020u0(this.f19831o, this.f19832p, null), 3);
                break;
            default:
                AbstractC7635F.m13243x(this.f19830n, null, null, new C4999n0(this.f19831o, this.f19832p, null), 3);
                break;
        }
        return C0900B.f3255a;
    }
}
