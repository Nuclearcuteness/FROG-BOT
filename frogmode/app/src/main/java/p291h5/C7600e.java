package p291h5;

import com.google.android.gms.internal.cast.AbstractC6577C;
import p041E6.C0900B;
import p041E6.InterfaceC0906e;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p295i0.InterfaceC7738q;
import p320k5.C9132P2;
import p329l5.AbstractC9674J4;
import p329l5.AbstractC9778V1;
import p329l5.C9887g7;

/* renamed from: h5.e */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7600e implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f31369m;

    /* renamed from: n */
    public final /* synthetic */ boolean f31370n;

    /* renamed from: o */
    public final /* synthetic */ boolean f31371o;

    /* renamed from: p */
    public final /* synthetic */ int f31372p;

    /* renamed from: q */
    public final /* synthetic */ int f31373q;

    /* renamed from: r */
    public final /* synthetic */ Object f31374r;

    /* renamed from: s */
    public final /* synthetic */ Object f31375s;

    public /* synthetic */ C7600e(C7596a c7596a, int i8, int i9, boolean z8, boolean z9, InterfaceC7738q interfaceC7738q, int i10) {
        this.f31369m = 0;
        this.f31374r = c7596a;
        this.f31372p = i8;
        this.f31373q = i9;
        this.f31370n = z8;
        this.f31371o = z9;
        this.f31375s = interfaceC7738q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f31369m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                C7596a c7596a = (C7596a) this.f31374r;
                boolean z8 = this.f31371o;
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) this.f31375s;
                AbstractC6577C.m11732t(c7596a, this.f31372p, this.f31373q, this.f31370n, z8, interfaceC7738q, (C5155q) obj, m8587h0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f31372p | 1);
                InterfaceC5044e interfaceC5044e = (InterfaceC5044e) this.f31375s;
                AbstractC9778V1.m15949k((C9132P2) this.f31374r, this.f31370n, this.f31371o, interfaceC5044e, (C5155q) obj, m8587h02, this.f31373q);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f31372p | 1);
                C9887g7 c9887g7 = (C9887g7) this.f31374r;
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f31375s;
                AbstractC9674J4.m15905c(c9887g7, this.f31370n, this.f31371o, interfaceC5040a, (C5155q) obj, m8587h03, this.f31373q);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C7600e(Object obj, boolean z8, boolean z9, InterfaceC0906e interfaceC0906e, int i8, int i9, int i10) {
        this.f31369m = i10;
        this.f31374r = obj;
        this.f31370n = z8;
        this.f31371o = z9;
        this.f31375s = interfaceC0906e;
        this.f31372p = i8;
        this.f31373q = i9;
    }
}
