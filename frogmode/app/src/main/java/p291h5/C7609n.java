package p291h5;

import java.util.Collection;
import java.util.Iterator;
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

/* renamed from: h5.n */
/* loaded from: classes3.dex */
public final class C7609n extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public int f31397o;

    /* renamed from: p */
    public /* synthetic */ Object f31398p;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7609n) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7609n c7609n = new C7609n(2, interfaceC2717d);
        c7609n.f31398p = obj;
        return c7609n;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x002b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003c A[LOOP:0: B:6:0x0036->B:8:0x003c, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0029 -> B:5:0x002c). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0281L c0281l;
        Iterator it;
        Iterable iterable;
        Iterator it2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f31397o;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            c0281l = (C0281L) this.f31398p;
            this.f31398p = c0281l;
            this.f31397o = 1;
            obj = c0281l.m614a(EnumC0294k.f958n, this);
            if (obj == enumC2975a) {
            }
            C0293j c0293j = (C0293j) obj;
            it = ((Iterable) c0293j.f953a).iterator();
            while (it.hasNext()) {
            }
            iterable = (Iterable) c0293j.f953a;
            if (iterable instanceof Collection) {
            }
            it2 = iterable.iterator();
            while (it2.hasNext()) {
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c0281l = (C0281L) this.f31398p;
        AbstractC4759u.m7881Y(obj);
        C0293j c0293j2 = (C0293j) obj;
        it = ((Iterable) c0293j2.f953a).iterator();
        while (it.hasNext()) {
            ((C0305v) it.next()).m695a();
        }
        iterable = (Iterable) c0293j2.f953a;
        if ((iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            it2 = iterable.iterator();
            while (it2.hasNext()) {
                if (((C0305v) it2.next()).f976d) {
                    this.f31398p = c0281l;
                    this.f31397o = 1;
                    obj = c0281l.m614a(EnumC0294k.f958n, this);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    C0293j c0293j22 = (C0293j) obj;
                    it = ((Iterable) c0293j22.f953a).iterator();
                    while (it.hasNext()) {
                    }
                    iterable = (Iterable) c0293j22.f953a;
                    if (iterable instanceof Collection) {
                    }
                    it2 = iterable.iterator();
                    while (it2.hasNext()) {
                    }
                }
            }
        }
        return C0900B.f3255a;
    }
}
