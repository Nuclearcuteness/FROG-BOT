package p150R4;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p295i0.InterfaceC7738q;

/* renamed from: R4.k2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3910k2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14285m;

    /* renamed from: n */
    public final /* synthetic */ String f14286n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f14287o;

    /* renamed from: p */
    public final /* synthetic */ String f14288p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC7738q f14289q;

    /* renamed from: r */
    public final /* synthetic */ String f14290r;

    /* renamed from: s */
    public final /* synthetic */ int f14291s;

    /* renamed from: t */
    public final /* synthetic */ int f14292t;

    public /* synthetic */ C3910k2(String str, InterfaceC5042c interfaceC5042c, String str2, InterfaceC7738q interfaceC7738q, String str3, int i8, int i9, int i10) {
        this.f14285m = i10;
        this.f14286n = str;
        this.f14287o = interfaceC5042c;
        this.f14288p = str2;
        this.f14289q = interfaceC7738q;
        this.f14290r = str3;
        this.f14291s = i8;
        this.f14292t = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14285m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f14291s | 1);
                String str = this.f14288p;
                String str2 = this.f14290r;
                int i8 = this.f14292t;
                AbstractC3780G1.m6994J(m8587h0, i8, this.f14287o, (C5155q) obj, this.f14289q, this.f14286n, str, str2);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f14291s | 1);
                String str3 = this.f14288p;
                String str4 = this.f14290r;
                int i9 = this.f14292t;
                AbstractC3780G1.m6994J(m8587h02, i9, this.f14287o, (C5155q) obj, this.f14289q, this.f14286n, str3, str4);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f14291s | 1);
                String str5 = this.f14288p;
                String str6 = this.f14290r;
                InterfaceC7738q interfaceC7738q = this.f14289q;
                int i10 = this.f14292t;
                AbstractC3780G1.m6997M(m8587h03, i10, this.f14287o, (C5155q) obj, interfaceC7738q, this.f14286n, str5, str6);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3910k2(String str, InterfaceC5042c interfaceC5042c, String str2, String str3, InterfaceC7738q interfaceC7738q, int i8, int i9) {
        this.f14285m = 2;
        this.f14286n = str;
        this.f14287o = interfaceC5042c;
        this.f14288p = str2;
        this.f14290r = str3;
        this.f14289q = interfaceC7738q;
        this.f14291s = i8;
        this.f14292t = i9;
    }
}
