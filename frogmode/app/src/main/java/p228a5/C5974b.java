package p228a5;

import com.google.android.gms.internal.cast.AbstractC6581D;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;

/* renamed from: a5.b */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5974b implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f23699m;

    /* renamed from: n */
    public final /* synthetic */ String f23700n;

    /* renamed from: o */
    public final /* synthetic */ String f23701o;

    /* renamed from: p */
    public final /* synthetic */ int f23702p;

    public /* synthetic */ C5974b(int i8, int i9, String str, String str2) {
        this.f23699m = i9;
        this.f23700n = str;
        this.f23701o = str2;
        this.f23702p = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f23699m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC5988i.m9873q(this.f23700n, this.f23701o, c5155q, AbstractC5157r.m8587h0(this.f23702p | 1));
                break;
            default:
                AbstractC6581D.m11777b(this.f23700n, this.f23701o, c5155q, AbstractC5157r.m8587h0(this.f23702p | 1));
                break;
        }
        return C0900B.f3255a;
    }
}
