package p219Z4;

import com.google.android.gms.internal.cast.AbstractC6569A;
import p041E6.C0900B;
import p140Q3.AbstractC3656a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p222a.AbstractC5852a;
import p295i0.InterfaceC7738q;
import p320k5.C9132P2;
import p320k5.EnumC9062H4;
import p408v0.C11428g;

/* renamed from: Z4.z */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5842z implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f23046m = 0;

    /* renamed from: n */
    public final /* synthetic */ String f23047n;

    /* renamed from: o */
    public final /* synthetic */ Object f23048o;

    /* renamed from: p */
    public final /* synthetic */ int f23049p;

    /* renamed from: q */
    public final /* synthetic */ int f23050q;

    /* renamed from: r */
    public final /* synthetic */ Object f23051r;

    /* renamed from: s */
    public final /* synthetic */ Object f23052s;

    public /* synthetic */ C5842z(String str, InterfaceC5040a interfaceC5040a, String str2, InterfaceC5040a interfaceC5040a2, int i8, int i9) {
        this.f23047n = str;
        this.f23048o = interfaceC5040a;
        this.f23051r = str2;
        this.f23052s = interfaceC5040a2;
        this.f23049p = i8;
        this.f23050q = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f23046m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f23049p | 1);
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f23052s;
                AbstractC3656a.m6794a(this.f23047n, (InterfaceC5040a) this.f23048o, (String) this.f23051r, interfaceC5040a, (C5155q) obj, m8587h0, this.f23050q);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f23049p | 1);
                C11428g c11428g = (C11428g) this.f23051r;
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) this.f23052s;
                AbstractC5852a.m9672k(c11428g, this.f23047n, (InterfaceC5040a) this.f23048o, interfaceC7738q, (C5155q) obj, m8587h02, this.f23050q);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f23049p | 1);
                C9132P2 c9132p2 = (C9132P2) this.f23052s;
                AbstractC6569A.m11648a(this.f23047n, (EnumC9062H4) this.f23051r, (InterfaceC7738q) this.f23048o, c9132p2, (C5155q) obj, m8587h03, this.f23050q);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C5842z(String str, EnumC9062H4 enumC9062H4, InterfaceC7738q interfaceC7738q, C9132P2 c9132p2, int i8, int i9) {
        this.f23047n = str;
        this.f23051r = enumC9062H4;
        this.f23048o = interfaceC7738q;
        this.f23052s = c9132p2;
        this.f23049p = i8;
        this.f23050q = i9;
    }

    public /* synthetic */ C5842z(C11428g c11428g, String str, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, int i8, int i9) {
        this.f23051r = c11428g;
        this.f23047n = str;
        this.f23048o = interfaceC5040a;
        this.f23052s = interfaceC7738q;
        this.f23049p = i8;
        this.f23050q = i9;
    }
}
