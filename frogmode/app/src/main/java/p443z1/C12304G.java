package p443z1;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;

/* renamed from: z1.G */
/* loaded from: classes.dex */
public final class C12304G extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public Object f51995q;

    /* renamed from: r */
    public int f51996r;

    /* renamed from: s */
    public final /* synthetic */ C12309L f51997s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC2723j f51998t;

    /* renamed from: u */
    public final /* synthetic */ AbstractC3103i f51999u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C12304G(C12309L c12309l, InterfaceC2723j interfaceC2723j, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f51997s = c12309l;
        this.f51998t = interfaceC2723j;
        this.f51999u = (AbstractC3103i) interfaceC5044e;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.e] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        ?? r12 = this.f51999u;
        return new C12304G(this.f51997s, this.f51998t, r12, (InterfaceC2717d) obj).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004c, code lost:
    
        if (r9 == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0034, code lost:
    
        if (r9 == r0) goto L29;
     */
    /* JADX WARN: Type inference failed for: r6v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C12331e c12331e;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51996r;
        C12309L c12309l = this.f51997s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f51996r = 1;
            obj = C12309L.m19554f(c12309l, true, this);
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj2 = this.f51995q;
                    AbstractC4759u.m7881Y(obj);
                    return obj2;
                }
                c12331e = (C12331e) this.f51995q;
                AbstractC4759u.m7881Y(obj);
                Object obj3 = c12331e.f52090b;
                if ((obj3 != null ? obj3.hashCode() : 0) != c12331e.f52091c) {
                    throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
                }
                if (!AbstractC5444k.m9023c(c12331e.f52090b, obj)) {
                    this.f51995q = obj;
                    this.f51996r = 3;
                    if (c12309l.m19558j(obj, true, this) == enumC2975a) {
                        return enumC2975a;
                    }
                }
                return obj;
            }
            AbstractC4759u.m7881Y(obj);
        }
        c12331e = (C12331e) obj;
        C12303F c12303f = new C12303F(this.f51999u, c12331e, null);
        this.f51995q = c12331e;
        this.f51996r = 2;
        obj = AbstractC7635F.m13216H(this.f51998t, c12303f, this);
    }
}
