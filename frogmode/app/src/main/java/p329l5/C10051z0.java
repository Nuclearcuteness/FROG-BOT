package p329l5;

import com.google.android.gms.internal.cast.AbstractC6569A;
import com.google.android.gms.internal.cast.AbstractC6581D;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;

/* renamed from: l5.z0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C10051z0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f43141m;

    /* renamed from: n */
    public final /* synthetic */ String f43142n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f43143o;

    /* renamed from: p */
    public final /* synthetic */ int f43144p;

    public /* synthetic */ C10051z0(String str, InterfaceC5042c interfaceC5042c, int i8, int i9) {
        this.f43141m = i9;
        this.f43142n = str;
        this.f43143o = interfaceC5042c;
        this.f43144p = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        Integer num = (Integer) obj2;
        switch (this.f43141m) {
            case 0:
                num.getClass();
                AbstractC6569A.m11665p(this.f43142n, this.f43143o, c5155q, AbstractC5157r.m8587h0(this.f43144p | 1));
                break;
            case 1:
                num.intValue();
                AbstractC6581D.m11786k(this.f43142n, this.f43143o, c5155q, AbstractC5157r.m8587h0(this.f43144p | 1));
                break;
            default:
                num.intValue();
                AbstractC6581D.m11786k(this.f43142n, this.f43143o, c5155q, AbstractC5157r.m8587h0(this.f43144p | 1));
                break;
        }
        return C0900B.f3255a;
    }
}
