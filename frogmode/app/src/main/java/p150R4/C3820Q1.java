package p150R4;

import com.anilili.data.model.AppNotification;
import com.google.android.gms.internal.cast.AbstractC6581D;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p211Y4.AbstractC5773p;
import p295i0.InterfaceC7738q;

/* renamed from: R4.Q1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3820Q1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f13868m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f13869n;

    /* renamed from: o */
    public final /* synthetic */ boolean f13870o;

    /* renamed from: p */
    public final /* synthetic */ int f13871p;

    /* renamed from: q */
    public final /* synthetic */ int f13872q;

    /* renamed from: r */
    public final /* synthetic */ Object f13873r;

    public /* synthetic */ C3820Q1(AppNotification appNotification, InterfaceC5040a interfaceC5040a, boolean z8, int i8, int i9) {
        this.f13868m = 1;
        this.f13873r = appNotification;
        this.f13869n = interfaceC5040a;
        this.f13870o = z8;
        this.f13871p = i8;
        this.f13872q = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f13868m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f13871p | 1);
                InterfaceC5040a interfaceC5040a = this.f13869n;
                AbstractC3823R1.m7053a((InterfaceC7738q) this.f13873r, this.f13870o, interfaceC5040a, (C5155q) obj, m8587h0, this.f13872q);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f13871p | 1);
                AppNotification appNotification = (AppNotification) this.f13873r;
                boolean z8 = this.f13870o;
                AbstractC5773p.m9554b(appNotification, this.f13869n, z8, (C5155q) obj, m8587h02, this.f13872q);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f13871p | 1);
                InterfaceC5040a interfaceC5040a2 = this.f13869n;
                AbstractC6581D.m11778c((String) this.f13873r, this.f13870o, interfaceC5040a2, (C5155q) obj, m8587h03, this.f13872q);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3820Q1(Object obj, boolean z8, InterfaceC5040a interfaceC5040a, int i8, int i9, int i10) {
        this.f13868m = i10;
        this.f13873r = obj;
        this.f13870o = z8;
        this.f13869n = interfaceC5040a;
        this.f13871p = i8;
        this.f13872q = i9;
    }
}
