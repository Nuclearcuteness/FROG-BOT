package p043F;

import p009B0.AbstractC0277H;
import p009B0.C0281L;
import p009B0.C0293j;
import p009B0.C0305v;
import p009B0.EnumC0294k;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p350o0.C10333c;
import p432y.AbstractC12018j1;

/* renamed from: F.h */
/* loaded from: classes3.dex */
public final class C0969h extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public C0305v f3513o;

    /* renamed from: p */
    public C0305v f3514p;

    /* renamed from: q */
    public int f3515q;

    /* renamed from: r */
    public /* synthetic */ Object f3516r;

    /* renamed from: s */
    public final /* synthetic */ C0966e f3517s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0969h(C0966e c0966e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f3517s = c0966e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0969h) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0969h c0969h = new C0969h(this.f3517s, interfaceC2717d);
        c0969h.f3516r = obj;
        return c0969h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0063, code lost:
    
        if (r13 == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0065, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003d, code lost:
    
        if (r13 == r0) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008b  */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0063 -> B:6:0x0066). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0281L c0281l;
        C0281L c0281l2;
        C0305v c0305v;
        C0305v c0305v2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f3515q;
        EnumC0294k enumC0294k = EnumC0294k.f957m;
        C0966e c0966e = this.f3517s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            c0281l = (C0281L) this.f3516r;
            this.f3516r = c0281l;
            this.f3515q = 1;
            obj = AbstractC12018j1.m19206b(c0281l, false, enumC0294k, this);
        } else if (i8 == 1) {
            c0281l = (C0281L) this.f3516r;
            AbstractC4759u.m7881Y(obj);
        } else {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0305v = this.f3514p;
            c0305v2 = this.f3513o;
            c0281l2 = (C0281L) this.f3516r;
            AbstractC4759u.m7881Y(obj);
            C0293j c0293j = (C0293j) obj;
            ?? r8 = c0293j.f953a;
            int size = r8.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size) {
                    c0305v = (C0305v) c0293j.f953a.get(0);
                    break;
                }
                if (!AbstractC0277H.m598c((C0305v) r8.get(i9))) {
                    break;
                }
                i9++;
            }
            if (c0305v == null) {
                long m16536i = C10333c.m16536i(c0305v.f975c, c0305v2.f975c);
                c0966e.getClass();
                c0966e.f3442a.setValue(new C10333c(m16536i));
                return C0900B.f3255a;
            }
            this.f3516r = c0281l2;
            this.f3513o = c0305v2;
            this.f3514p = c0305v;
            this.f3515q = 2;
            obj = c0281l2.m614a(enumC0294k, this);
        }
        c0966e.getClass();
        c0966e.f3442a.setValue(new C10333c(0L));
        c0281l2 = c0281l;
        c0305v = null;
        c0305v2 = (C0305v) obj;
        if (c0305v == null) {
        }
    }
}
