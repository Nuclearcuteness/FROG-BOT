package p180V0;

import java.util.List;
import p028D1.C0543o;
import p041E6.C0900B;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.InterfaceC5113U0;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p293h7.AbstractC7635F;

/* renamed from: V0.c */
/* loaded from: classes3.dex */
public final class C4854c implements InterfaceC5113U0 {

    /* renamed from: m */
    public final List f19440m;

    /* renamed from: n */
    public final C4848C f19441n;

    /* renamed from: o */
    public final InterfaceC5042c f19442o;

    /* renamed from: p */
    public final C5136g0 f19443p;

    /* renamed from: q */
    public boolean f19444q = true;

    public C4854c(List list, Object obj, C4848C c4848c, C6491A c6491a, InterfaceC5042c interfaceC5042c, C0543o c0543o) {
        this.f19440m = list;
        this.f19441n = c4848c;
        this.f19442o = interfaceC5042c;
        this.f19443p = AbstractC5157r.m8564S(obj, C5112U.f20651r);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00ad A[Catch: all -> 0x0038, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0038, blocks: (B:13:0x0033, B:16:0x00ad), top: B:12:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x00ad -> B:14:0x00b6). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m8028a(AbstractC3097c abstractC3097c) {
        C4853b c4853b;
        int i8;
        C4854c c4854c;
        int size;
        List list;
        int i9;
        InterfaceC5042c interfaceC5042c;
        C4850E c4850e;
        if (abstractC3097c instanceof C4853b) {
            c4853b = (C4853b) abstractC3097c;
            int i10 = c4853b.f19439w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4853b.f19439w = i10 - Integer.MIN_VALUE;
                Object obj = c4853b.f19437u;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c4853b.f19439w;
                C0900B c0900b = C0900B.f3255a;
                if (i8 == 0) {
                    if (i8 == 1) {
                        int i11 = c4853b.f19436t;
                        int i12 = c4853b.f19435s;
                        C4876y c4876y = c4853b.f19434r;
                        List list2 = c4853b.f19433q;
                        C4854c c4854c2 = c4853b.f19432p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            if (obj != null) {
                                C4848C c4848c = c4854c2.f19441n;
                                Object m8907T = AbstractC5427e.m8907T(c4848c.f19426d, obj, c4876y, c4848c.f19424b, c4848c.f19425c);
                                C5136g0 c5136g0 = c4854c2.f19443p;
                                c5136g0.setValue(m8907T);
                                InterfaceC2723j interfaceC2723j = c4853b.f11112n;
                                AbstractC5444k.m9025e(interfaceC2723j);
                                boolean m13241v = AbstractC7635F.m13241v(interfaceC2723j);
                                c4854c2.f19444q = false;
                                c4850e = new C4850E(c5136g0.getValue(), m13241v);
                                interfaceC5042c = c4854c2.f19442o;
                                interfaceC5042c.mo350c(c4850e);
                                return c0900b;
                            }
                            c4853b.f19432p = c4854c2;
                            c4853b.f19433q = list2;
                            c4853b.f19434r = null;
                            c4853b.f19435s = i12;
                            c4853b.f19436t = i11;
                            c4853b.f19439w = 2;
                            if (AbstractC7635F.m13219K(c4853b) == enumC2975a) {
                                return enumC2975a;
                            }
                            size = i11;
                            i9 = i12;
                            list = list2;
                            c4854c = c4854c2;
                        } catch (Throwable th) {
                            th = th;
                            c4854c = c4854c2;
                        }
                    } else {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        size = c4853b.f19436t;
                        i9 = c4853b.f19435s;
                        list = c4853b.f19433q;
                        c4854c = c4853b.f19432p;
                        try {
                            AbstractC4759u.m7881Y(obj);
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    i9++;
                    if (i9 < size) {
                        ((C4876y) list.get(i9)).getClass();
                        i9++;
                        if (i9 < size) {
                            InterfaceC2723j interfaceC2723j2 = c4853b.f11112n;
                            AbstractC5444k.m9025e(interfaceC2723j2);
                            boolean m13241v2 = AbstractC7635F.m13241v(interfaceC2723j2);
                            c4854c.f19444q = false;
                            c4850e = new C4850E(c4854c.f19443p.getValue(), m13241v2);
                            interfaceC5042c = c4854c.f19442o;
                            interfaceC5042c.mo350c(c4850e);
                            return c0900b;
                        }
                    }
                } else {
                    AbstractC4759u.m7881Y(obj);
                    try {
                        List list3 = this.f19440m;
                        size = list3.size();
                        c4854c = this;
                        list = list3;
                        i9 = 0;
                        if (i9 < size) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        c4854c = this;
                    }
                }
                InterfaceC2723j interfaceC2723j3 = c4853b.f11112n;
                AbstractC5444k.m9025e(interfaceC2723j3);
                boolean m13241v3 = AbstractC7635F.m13241v(interfaceC2723j3);
                c4854c.f19444q = false;
                c4854c.f19442o.mo350c(new C4850E(c4854c.f19443p.getValue(), m13241v3));
                throw th;
            }
        }
        c4853b = new C4853b(this, abstractC3097c);
        Object obj2 = c4853b.f19437u;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c4853b.f19439w;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 == 0) {
        }
        InterfaceC2723j interfaceC2723j32 = c4853b.f11112n;
        AbstractC5444k.m9025e(interfaceC2723j32);
        boolean m13241v32 = AbstractC7635F.m13241v(interfaceC2723j32);
        c4854c.f19444q = false;
        c4854c.f19442o.mo350c(new C4850E(c4854c.f19443p.getValue(), m13241v32));
        throw th;
    }

    @Override // p188W.InterfaceC5113U0
    public final Object getValue() {
        return this.f19443p.getValue();
    }
}
