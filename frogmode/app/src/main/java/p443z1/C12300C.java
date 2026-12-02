package p443z1;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: z1.C */
/* loaded from: classes3.dex */
public final class C12300C extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f51980q;

    /* renamed from: r */
    public int f51981r;

    /* renamed from: s */
    public /* synthetic */ boolean f51982s;

    /* renamed from: t */
    public final /* synthetic */ C12309L f51983t;

    /* renamed from: u */
    public final /* synthetic */ int f51984u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12300C(C12309L c12309l, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51983t = c12309l;
        this.f51984u = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((C12300C) mo4m((InterfaceC2717d) obj2, bool)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12300C c12300c = new C12300C(this.f51983t, this.f51984u, interfaceC2717d);
        c12300c.f51982s = ((Boolean) obj).booleanValue();
        return c12300c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x002f, code lost:
    
        if (r7 == r0) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0055  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        boolean z8;
        Object obj2;
        int i8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f51981r;
        C12309L c12309l = this.f51983t;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            z8 = this.f51982s;
            this.f51982s = z8;
            this.f51981r = 1;
            obj = c12309l.m19557i(this);
        } else {
            if (i9 != 1) {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f51980q;
                AbstractC4759u.m7881Y(obj);
                i8 = ((Number) obj).intValue();
                return new C12331e(obj2, obj2 != null ? obj2.hashCode() : 0, i8);
            }
            z8 = this.f51982s;
            AbstractC4759u.m7881Y(obj);
        }
        if (!z8) {
            obj2 = obj;
            i8 = this.f51984u;
            return new C12331e(obj2, obj2 != null ? obj2.hashCode() : 0, i8);
        }
        C12332e0 m19555g = c12309l.m19555g();
        this.f51980q = obj;
        this.f51981r = 2;
        Integer m19567a = m19555g.m19567a();
        if (m19567a != enumC2975a) {
            obj2 = obj;
            obj = m19567a;
            i8 = ((Number) obj).intValue();
            return new C12331e(obj2, obj2 != null ? obj2.hashCode() : 0, i8);
        }
        return enumC2975a;
    }
}
