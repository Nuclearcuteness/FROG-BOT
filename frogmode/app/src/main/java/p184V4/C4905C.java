package p184V4;

import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.List;
import p015B6.C0377o;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p244c1.AbstractC6463r;
import p295i0.C7735n;
import p320k5.C9132P2;
import p320k5.C9181U7;

/* renamed from: V4.C */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4905C implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f19645m = 1;

    /* renamed from: n */
    public final /* synthetic */ int f19646n;

    /* renamed from: o */
    public final /* synthetic */ Object f19647o;

    /* renamed from: p */
    public final /* synthetic */ int f19648p;

    /* renamed from: q */
    public final /* synthetic */ boolean f19649q;

    /* renamed from: r */
    public final /* synthetic */ Object f19650r;

    /* renamed from: s */
    public final /* synthetic */ Object f19651s;

    public /* synthetic */ C4905C(int i8, String str, int i9, boolean z8, InterfaceC5040a interfaceC5040a, C7735n c7735n, int i10) {
        this.f19646n = i8;
        this.f19647o = str;
        this.f19648p = i9;
        this.f19649q = z8;
        this.f19650r = interfaceC5040a;
        this.f19651s = c7735n;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f19645m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f19646n | 1);
                C0377o c0377o = (C0377o) this.f19651s;
                AbstractC4912E0.m8165b((String) this.f19647o, this.f19649q, (InterfaceC5040a) this.f19650r, c0377o, (C5155q) obj, m8587h0, this.f19648p);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(1);
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f19650r;
                C7735n c7735n = (C7735n) this.f19651s;
                AbstractC6463r.m11196p(this.f19646n, (String) this.f19647o, this.f19648p, this.f19649q, interfaceC5040a, c7735n, (C5155q) obj, m8587h02);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f19646n | 1);
                boolean z8 = this.f19649q;
                AbstractC6689e.m11969m((C9181U7) this.f19647o, (C9132P2) this.f19650r, (List) this.f19651s, z8, (C5155q) obj, m8587h03, this.f19648p);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4905C(String str, boolean z8, InterfaceC5040a interfaceC5040a, C0377o c0377o, int i8, int i9) {
        this.f19647o = str;
        this.f19649q = z8;
        this.f19650r = interfaceC5040a;
        this.f19651s = c0377o;
        this.f19646n = i8;
        this.f19648p = i9;
    }

    public /* synthetic */ C4905C(C9181U7 c9181u7, C9132P2 c9132p2, List list, boolean z8, int i8, int i9) {
        this.f19647o = c9181u7;
        this.f19650r = c9132p2;
        this.f19651s = list;
        this.f19649q = z8;
        this.f19646n = i8;
        this.f19648p = i9;
    }
}
