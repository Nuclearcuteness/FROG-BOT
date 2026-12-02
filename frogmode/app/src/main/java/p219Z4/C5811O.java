package p219Z4;

import p039E4.C0812O;
import p041E6.C0900B;
import p041E6.C0907f;
import p057G4.C1264W;
import p057G4.C1272c;
import p057G4.C1293v;
import p057G4.InterfaceC1255M;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p445z3.C12387i;
import p446z4.C12434c;
import p446z4.C12438e;
import p446z4.C12447k;
import p446z4.EnumC12436d;

/* renamed from: Z4.O */
/* loaded from: classes3.dex */
public final class C5811O extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f22940q;

    /* renamed from: r */
    public /* synthetic */ Object f22941r;

    /* renamed from: s */
    public final /* synthetic */ C5457x f22942s;

    /* renamed from: t */
    public final /* synthetic */ C5816U f22943t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5811O(C5457x c5457x, C5816U c5816u, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22942s = c5457x;
        this.f22943t = c5816u;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5811O) mo4m((InterfaceC2717d) obj2, (C1264W) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5811O c5811o = new C5811O(this.f22942s, this.f22943t, interfaceC2717d);
        c5811o.f22941r = obj;
        return c5811o;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0077, code lost:
    
        if (r6 == r0) goto L23;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m19665b;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f22940q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        C1264W c1264w = (C1264W) this.f22941r;
        String str = c1264w.f4362b;
        this.f22943t.getClass();
        if (AbstractC5444k.m9023c(str, "anilist")) {
            C12387i c12387i = EnumC12436d.f52427n;
            str = "AniList";
        } else if (AbstractC5444k.m9023c(str, "mal")) {
            C12387i c12387i2 = EnumC12436d.f52427n;
            str = "MyAnimeList";
        }
        this.f22942s.f22113m = str;
        this.f22940q = 1;
        InterfaceC1255M interfaceC1255M = c1264w.f4361a;
        if (interfaceC1255M instanceof C1272c) {
            String str2 = ((C1272c) interfaceC1255M).f4393a;
            AbstractC5444k.m9028h(str2, "token");
            C12438e c12438e = C12438e.f52436a;
            C12438e.m19672g(str2);
            C12447k c12447k = C12447k.f52458a;
            C12447k.m19684i();
            C0812O c0812o = C0812O.f2913a;
            C0812O.m1848d();
            C0812O.m1863t();
        } else {
            if (!(interfaceC1255M instanceof C1293v)) {
                throw new C0907f();
            }
            m19665b = C12434c.f52426a.m19665b(((C1293v) interfaceC1255M).f4430a, c1264w.f4363c, this);
        }
        m19665b = c0900b;
        return m19665b == enumC2975a ? enumC2975a : c0900b;
    }
}
