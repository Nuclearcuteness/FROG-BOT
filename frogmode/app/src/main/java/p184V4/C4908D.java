package p184V4;

import java.util.List;
import java.util.Map;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p261e0.C6928a;
import p295i0.InterfaceC7738q;
import p329l5.AbstractC9778V1;

/* renamed from: V4.D */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4908D implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f19659m;

    /* renamed from: n */
    public final /* synthetic */ Object f19660n;

    /* renamed from: o */
    public final /* synthetic */ Object f19661o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f19662p;

    /* renamed from: q */
    public final /* synthetic */ float f19663q;

    /* renamed from: r */
    public final /* synthetic */ boolean f19664r;

    /* renamed from: s */
    public final /* synthetic */ Object f19665s;

    /* renamed from: t */
    public final /* synthetic */ int f19666t;

    /* renamed from: u */
    public final /* synthetic */ int f19667u;

    public /* synthetic */ C4908D(String str, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, float f8, boolean z8, C6928a c6928a, int i8, int i9) {
        this.f19659m = 2;
        this.f19660n = str;
        this.f19662p = interfaceC5040a;
        this.f19661o = interfaceC7738q;
        this.f19663q = f8;
        this.f19664r = z8;
        this.f19665s = c6928a;
        this.f19666t = i8;
        this.f19667u = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f19659m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f19666t | 1);
                Map map = (Map) this.f19665s;
                AbstractC4912E0.m8170g((List) this.f19660n, (InterfaceC5042c) this.f19661o, this.f19662p, this.f19663q, this.f19664r, map, (C5155q) obj, m8587h0, this.f19667u);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f19666t | 1);
                Map map2 = (Map) this.f19665s;
                AbstractC4912E0.m8170g((List) this.f19660n, (InterfaceC5042c) this.f19661o, this.f19662p, this.f19663q, this.f19664r, map2, (C5155q) obj, m8587h02, this.f19667u);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f19666t | 1);
                C6928a c6928a = (C6928a) this.f19665s;
                AbstractC9778V1.m15948j((String) this.f19660n, this.f19662p, (InterfaceC7738q) this.f19661o, this.f19663q, this.f19664r, c6928a, (C5155q) obj, m8587h03, this.f19667u);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4908D(List list, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, float f8, boolean z8, Map map, int i8, int i9, int i10) {
        this.f19659m = i10;
        this.f19660n = list;
        this.f19661o = interfaceC5042c;
        this.f19662p = interfaceC5040a;
        this.f19663q = f8;
        this.f19664r = z8;
        this.f19665s = map;
        this.f19666t = i8;
        this.f19667u = i9;
    }
}
