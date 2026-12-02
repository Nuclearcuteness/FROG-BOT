package p443z1;

import java.io.Serializable;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.C5455v;
import p195W6.C5457x;

/* renamed from: z1.D */
/* loaded from: classes3.dex */
public final class C12301D extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public Serializable f51985q;

    /* renamed from: r */
    public int f51986r;

    /* renamed from: s */
    public final /* synthetic */ C5457x f51987s;

    /* renamed from: t */
    public final /* synthetic */ C12309L f51988t;

    /* renamed from: u */
    public final /* synthetic */ C5455v f51989u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12301D(C5457x c5457x, C12309L c12309l, C5455v c5455v, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f51987s = c5457x;
        this.f51988t = c12309l;
        this.f51989u = c5455v;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        return new C12301D(this.f51987s, this.f51988t, this.f51989u, (InterfaceC2717d) obj).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x006c, code lost:
    
        if (r9 != r0) goto L31;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C5457x c5457x;
        C5455v c5455v;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51986r;
        C5455v c5455v2 = this.f51989u;
        C5457x c5457x2 = this.f51987s;
        C12309L c12309l = this.f51988t;
        try {
        } catch (C12329d unused) {
            Object obj2 = c5457x2.f22113m;
            this.f51985q = c5455v2;
            this.f51986r = 3;
            obj = c12309l.m19558j(obj2, true, this);
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f51985q = c5457x2;
            this.f51986r = 1;
            obj = c12309l.m19557i(this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            c5457x = c5457x2;
        } else {
            if (i8 != 1) {
                if (i8 == 2) {
                    c5455v = (C5455v) this.f51985q;
                    AbstractC4759u.m7881Y(obj);
                    c5455v.f22111m = ((Number) obj).intValue();
                    return C0900B.f3255a;
                }
                if (i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c5455v2 = (C5455v) this.f51985q;
                AbstractC4759u.m7881Y(obj);
                c5455v2.f22111m = ((Number) obj).intValue();
                return C0900B.f3255a;
            }
            c5457x = (C5457x) this.f51985q;
            AbstractC4759u.m7881Y(obj);
        }
        c5457x.f22113m = obj;
        C12332e0 m19555g = c12309l.m19555g();
        this.f51985q = c5455v2;
        this.f51986r = 2;
        obj = m19555g.m19567a();
        if (obj == enumC2975a) {
            return enumC2975a;
        }
        c5455v = c5455v2;
        c5455v.f22111m = ((Number) obj).intValue();
        return C0900B.f3255a;
    }
}
