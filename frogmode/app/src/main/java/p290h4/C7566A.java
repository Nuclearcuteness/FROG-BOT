package p290h4;

import com.google.android.gms.internal.cast.AbstractC6569A;
import p041E6.C0900B;
import p044F0.InterfaceC1031j;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p261e0.C6928a;
import p295i0.C7735n;
import p295i0.InterfaceC7725d;
import p300i5.AbstractC7937O3;

/* renamed from: h4.A */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7566A implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f31251m = 0;

    /* renamed from: n */
    public final /* synthetic */ boolean f31252n;

    /* renamed from: o */
    public final /* synthetic */ float f31253o;

    /* renamed from: p */
    public final /* synthetic */ int f31254p;

    /* renamed from: q */
    public final /* synthetic */ Object f31255q;

    /* renamed from: r */
    public final /* synthetic */ Object f31256r;

    /* renamed from: s */
    public final /* synthetic */ Object f31257s;

    /* renamed from: t */
    public final /* synthetic */ Object f31258t;

    /* renamed from: u */
    public final /* synthetic */ Object f31259u;

    public /* synthetic */ C7566A(C7595z c7595z, C7735n c7735n, C7583n c7583n, InterfaceC7725d interfaceC7725d, InterfaceC1031j interfaceC1031j, float f8, boolean z8, int i8) {
        this.f31255q = c7595z;
        this.f31256r = c7735n;
        this.f31257s = c7583n;
        this.f31258t = interfaceC7725d;
        this.f31259u = interfaceC1031j;
        this.f31253o = f8;
        this.f31252n = z8;
        this.f31254p = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f31251m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f31254p | 1);
                float f8 = this.f31253o;
                boolean z8 = this.f31252n;
                AbstractC6569A.m11671v((C7595z) this.f31255q, (C7735n) this.f31256r, (C7583n) this.f31257s, (InterfaceC7725d) this.f31258t, (InterfaceC1031j) this.f31259u, f8, z8, (C5155q) obj, m8587h0);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f31254p | 1);
                String str = (String) this.f31255q;
                String str2 = (String) this.f31256r;
                String str3 = (String) this.f31257s;
                C6928a c6928a = (C6928a) this.f31259u;
                AbstractC7937O3.m13559i(str, str2, str3, (InterfaceC5040a) this.f31258t, this.f31252n, this.f31253o, c6928a, (C5155q) obj, m8587h02);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C7566A(String str, String str2, String str3, InterfaceC5040a interfaceC5040a, boolean z8, float f8, C6928a c6928a, int i8) {
        this.f31255q = str;
        this.f31256r = str2;
        this.f31257s = str3;
        this.f31258t = interfaceC5040a;
        this.f31252n = z8;
        this.f31253o = f8;
        this.f31259u = c6928a;
        this.f31254p = i8;
    }
}
