package p273f5;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p241b7.AbstractC6437i;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7937O3;

/* renamed from: f5.F1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7201F1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f28995m = 1;

    /* renamed from: n */
    public final /* synthetic */ long f28996n;

    /* renamed from: o */
    public final /* synthetic */ int f28997o;

    /* renamed from: p */
    public final /* synthetic */ int f28998p;

    /* renamed from: q */
    public final /* synthetic */ Object f28999q;

    public /* synthetic */ C7201F1(int i8, int i9, long j8, String str) {
        this.f28999q = str;
        this.f28996n = j8;
        this.f28997o = i8;
        this.f28998p = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f28995m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f28997o | 1);
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) this.f28999q;
                AbstractC6437i.m11045u(this.f28996n, interfaceC7738q, (C5155q) obj, m8587h0, this.f28998p);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f28997o | 1);
                long j8 = this.f28996n;
                AbstractC7937O3.m13562l((String) this.f28999q, j8, (C5155q) obj, m8587h02, this.f28998p);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C7201F1(long j8, InterfaceC7738q interfaceC7738q, int i8, int i9) {
        this.f28996n = j8;
        this.f28999q = interfaceC7738q;
        this.f28997o = i8;
        this.f28998p = i9;
    }
}
