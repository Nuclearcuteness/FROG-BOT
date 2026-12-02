package p300i5;

import com.anilili.data.model.StreamItem;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.List;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p247c4.AbstractC6513v;
import p295i0.C7735n;
import p320k5.C9132P2;
import p320k5.C9181U7;

/* renamed from: i5.N5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7930N5 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f33087m = 0;

    /* renamed from: n */
    public final /* synthetic */ String f33088n;

    /* renamed from: o */
    public final /* synthetic */ boolean f33089o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5042c f33090p;

    /* renamed from: q */
    public final /* synthetic */ int f33091q;

    /* renamed from: r */
    public final /* synthetic */ Object f33092r;

    /* renamed from: s */
    public final /* synthetic */ Object f33093s;

    /* renamed from: t */
    public final /* synthetic */ Object f33094t;

    /* renamed from: u */
    public final /* synthetic */ Object f33095u;

    public /* synthetic */ C7930N5(EnumC8040a enumC8040a, InterfaceC5042c interfaceC5042c, List list, String str, InterfaceC5042c interfaceC5042c2, boolean z8, C7735n c7735n, int i8) {
        this.f33092r = enumC8040a;
        this.f33090p = interfaceC5042c;
        this.f33094t = list;
        this.f33088n = str;
        this.f33093s = interfaceC5042c2;
        this.f33089o = z8;
        this.f33095u = c7735n;
        this.f33091q = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f33087m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f33091q | 1);
                boolean z8 = this.f33089o;
                C7735n c7735n = (C7735n) this.f33095u;
                AbstractC6513v.m11424s((EnumC8040a) this.f33092r, this.f33090p, (List) this.f33094t, this.f33088n, (InterfaceC5042c) this.f33093s, z8, c7735n, (C5155q) obj, m8587h0);
                break;
            default:
                ((Integer) obj2).intValue();
                AbstractC6689e.m11960d((C9181U7) this.f33092r, (C9132P2) this.f33093s, (StreamItem) this.f33094t, this.f33088n, this.f33089o, (InterfaceC5040a) this.f33095u, this.f33090p, (C5155q) obj, AbstractC5157r.m8587h0(this.f33091q | 1));
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C7930N5(C9181U7 c9181u7, C9132P2 c9132p2, StreamItem streamItem, String str, boolean z8, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, int i8) {
        this.f33092r = c9181u7;
        this.f33093s = c9132p2;
        this.f33094t = streamItem;
        this.f33088n = str;
        this.f33089o = z8;
        this.f33095u = interfaceC5040a;
        this.f33090p = interfaceC5042c;
        this.f33091q = i8;
    }
}
