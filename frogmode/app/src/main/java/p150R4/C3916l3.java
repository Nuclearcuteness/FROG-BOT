package p150R4;

import com.google.android.gms.internal.cast.AbstractC6581D;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p342n0.C10257p;

/* renamed from: R4.l3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3916l3 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14314m = 0;

    /* renamed from: n */
    public final /* synthetic */ boolean f14315n;

    /* renamed from: o */
    public final /* synthetic */ Object f14316o;

    /* renamed from: p */
    public final /* synthetic */ Object f14317p;

    /* renamed from: q */
    public final /* synthetic */ Object f14318q;

    /* renamed from: r */
    public final /* synthetic */ Object f14319r;

    /* renamed from: s */
    public final /* synthetic */ Object f14320s;

    public /* synthetic */ C3916l3(InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC7738q interfaceC7738q, boolean z8, C10257p c10257p, int i8) {
        this.f14316o = interfaceC5042c;
        this.f14317p = interfaceC5040a;
        this.f14318q = interfaceC5040a2;
        this.f14319r = interfaceC7738q;
        this.f14315n = z8;
        this.f14320s = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14314m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(197047);
                boolean z8 = this.f14315n;
                C10257p c10257p = (C10257p) this.f14320s;
                AbstractC3936p3.m7117b((InterfaceC5042c) this.f14316o, (InterfaceC5040a) this.f14317p, (InterfaceC5040a) this.f14318q, (InterfaceC7738q) this.f14319r, z8, c10257p, (C5155q) obj, m8587h0);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(1);
                String str = (String) this.f14319r;
                C7735n c7735n = (C7735n) this.f14320s;
                AbstractC6581D.m11781f(this.f14315n, (String) this.f14316o, (String) this.f14317p, (String) this.f14318q, str, c7735n, (C5155q) obj, m8587h02);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3916l3(boolean z8, String str, String str2, String str3, String str4, C7735n c7735n, int i8) {
        this.f14315n = z8;
        this.f14316o = str;
        this.f14317p = str2;
        this.f14318q = str3;
        this.f14319r = str4;
        this.f14320s = c7735n;
    }
}
