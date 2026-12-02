package p043F;

import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;
import p293h7.AbstractC7635F;
import p340m7.C10207e;

/* renamed from: F.t */
/* loaded from: classes3.dex */
public final class C0981t extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f3582n;

    /* renamed from: o */
    public final /* synthetic */ C0966e f3583o;

    /* renamed from: p */
    public final /* synthetic */ C10207e f3584p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0981t(int i8, C0966e c0966e, C10207e c10207e) {
        super(0);
        this.f3582n = i8;
        this.f3583o = c0966e;
        this.f3584p = c10207e;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        boolean z8;
        boolean z9;
        switch (this.f3582n) {
            case 0:
                C10207e c10207e = this.f3584p;
                C0966e c0966e = this.f3583o;
                if (c0966e.mo959a()) {
                    AbstractC7635F.m13243x(c10207e, null, null, new C0984w(c0966e, null), 3);
                    z8 = true;
                } else {
                    z8 = false;
                }
                return Boolean.valueOf(z8);
            default:
                C10207e c10207e2 = this.f3584p;
                C0966e c0966e2 = this.f3583o;
                if (c0966e2.mo962d()) {
                    AbstractC7635F.m13243x(c10207e2, null, null, new C0985x(c0966e2, null), 3);
                    z9 = true;
                } else {
                    z9 = false;
                }
                return Boolean.valueOf(z9);
        }
    }
}
