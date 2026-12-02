package p415w;

import java.util.ArrayList;
import p009B0.C0281L;
import p009B0.C0293j;
import p009B0.C0304u;
import p009B0.C0305v;
import p009B0.EnumC0294k;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p350o0.C10333c;
import p432y.AbstractC12018j1;

/* renamed from: w.m */
/* loaded from: classes3.dex */
public final class C11680m extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public int f49454o;

    /* renamed from: p */
    public /* synthetic */ Object f49455p;

    /* renamed from: q */
    public final /* synthetic */ C11684o f49456q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11680m(C11684o c11684o, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f49456q = c11684o;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11680m) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11680m c11680m = new C11680m(this.f49456q, interfaceC2717d);
        c11680m.f49455p = obj;
        return c11680m;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0055, code lost:
    
        if (r14 != r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0057, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0036, code lost:
    
        if (r14 == r0) goto L16;
     */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0055 -> B:6:0x0058). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0281L c0281l;
        Object obj2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f49454o;
        C11684o c11684o = this.f49456q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            c0281l = (C0281L) this.f49455p;
            this.f49455p = c0281l;
            this.f49454o = 1;
            obj = AbstractC12018j1.m19206b(c0281l, (r3 & 1) != 0, EnumC0294k.f958n, this);
        } else if (i8 == 1) {
            c0281l = (C0281L) this.f49455p;
            AbstractC4759u.m7881Y(obj);
        } else {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0281l = (C0281L) this.f49455p;
            AbstractC4759u.m7881Y(obj);
            ?? r14 = ((C0293j) obj).f953a;
            ArrayList arrayList = new ArrayList(r14.size());
            int size = r14.size();
            int i9 = 0;
            for (int i10 = 0; i10 < size; i10++) {
                Object obj3 = r14.get(i10);
                if (((C0305v) obj3).f976d) {
                    arrayList.add(obj3);
                }
            }
            int size2 = arrayList.size();
            while (true) {
                if (i9 >= size2) {
                    obj2 = null;
                    break;
                }
                obj2 = arrayList.get(i9);
                long j8 = ((C0305v) obj2).f973a;
                C0304u c0304u = c11684o.f49484s;
                if (AbstractC5147m.m8426E(c0304u) && j8 == c0304u.f972a) {
                    break;
                }
                i9++;
            }
            C0305v c0305v = (C0305v) obj2;
            if (c0305v == null) {
                c0305v = (C0305v) AbstractC1147p.m2301M0(arrayList);
            }
            if (c0305v != null) {
                c11684o.f49484s = new C0304u(c0305v.f973a);
                c11684o.f49478m = new C10333c(c0305v.f975c);
            }
            if (arrayList.isEmpty()) {
                c11684o.f49484s = null;
                return C0900B.f3255a;
            }
            this.f49455p = c0281l;
            this.f49454o = 2;
            obj = c0281l.m614a(EnumC0294k.f958n, this);
        }
        C0305v c0305v2 = (C0305v) obj;
        c11684o.f49484s = new C0304u(c0305v2.f973a);
        c11684o.f49478m = new C10333c(c0305v2.f975c);
        this.f49455p = c0281l;
        this.f49454o = 2;
        obj = c0281l.m614a(EnumC0294k.f958n, this);
    }
}
