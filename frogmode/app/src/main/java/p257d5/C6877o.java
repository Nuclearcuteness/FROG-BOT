package p257d5;

import com.google.android.gms.internal.cast.AbstractC6689e;
import java.io.Serializable;
import p041E6.C0900B;
import p041E6.InterfaceC0906e;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p304j$.time.ZoneId;
import p320k5.C9181U7;

/* renamed from: d5.o */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6877o implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f27576m;

    /* renamed from: n */
    public final /* synthetic */ boolean f27577n;

    /* renamed from: o */
    public final /* synthetic */ Object f27578o;

    /* renamed from: p */
    public final /* synthetic */ Serializable f27579p;

    /* renamed from: q */
    public final /* synthetic */ Object f27580q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC0906e f27581r;

    public /* synthetic */ C6877o(Object obj, Serializable serializable, boolean z8, Object obj2, InterfaceC0906e interfaceC0906e, int i8, int i9) {
        this.f27576m = i9;
        this.f27578o = obj;
        this.f27579p = serializable;
        this.f27577n = z8;
        this.f27580q = obj2;
        this.f27581r = interfaceC0906e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f27576m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                C6871i c6871i = (C6871i) this.f27578o;
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f27580q;
                InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) this.f27581r;
                AbstractC6858D.m12172e(c6871i, (ZoneId) this.f27579p, this.f27577n, interfaceC5042c, interfaceC5042c2, (C5155q) obj, m8587h0);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(1);
                String str = (String) this.f27580q;
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f27581r;
                AbstractC6689e.m11974r((C9181U7) this.f27578o, (String) this.f27579p, this.f27577n, str, interfaceC5040a, (C5155q) obj, m8587h02);
                break;
        }
        return C0900B.f3255a;
    }
}
