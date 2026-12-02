package p322k7;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p195W6.AbstractC5444k;
import p331l7.C10062A;

/* renamed from: k7.o */
/* loaded from: classes.dex */
public final class C9531o implements InterfaceC9517h {

    /* renamed from: m */
    public final /* synthetic */ InterfaceC9517h f40151m;

    /* renamed from: n */
    public final /* synthetic */ AbstractC3103i f40152n;

    /* JADX WARN: Multi-variable type inference failed */
    public C9531o(InterfaceC9517h interfaceC9517h, InterfaceC5045f interfaceC5045f) {
        this.f40151m = interfaceC9517h;
        this.f40152n = (AbstractC3103i) interfaceC5045f;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r2v4, types: [M6.i, V6.f] */
    /* JADX WARN: Type inference failed for: r9v6, types: [M6.i, V6.f] */
    @Override // p322k7.InterfaceC9517h
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5838b(InterfaceC9519i interfaceC9519i, InterfaceC2717d interfaceC2717d) {
        C9529n c9529n;
        EnumC2975a enumC2975a;
        int i8;
        C9531o c9531o;
        C9532o0 c9532o0;
        ?? r22;
        C10062A c10062a;
        Throwable th;
        C10062A c10062a2;
        ?? r9;
        try {
            if (interfaceC2717d instanceof C9529n) {
                c9529n = (C9529n) interfaceC2717d;
                int i9 = c9529n.f40146q;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c9529n.f40146q = i9 - Integer.MIN_VALUE;
                    Object obj = c9529n.f40145p;
                    enumC2975a = EnumC2975a.f10724m;
                    i8 = c9529n.f40146q;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        try {
                            InterfaceC9517h interfaceC9517h = this.f40151m;
                            c9529n.f40148s = this;
                            c9529n.f40149t = interfaceC9519i;
                            c9529n.f40146q = 1;
                            if (interfaceC9517h.mo5838b(interfaceC9519i, c9529n) != enumC2975a) {
                                c9531o = this;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            c9531o = this;
                            c9532o0 = new C9532o0(th);
                            r22 = c9531o.f40152n;
                            c9529n.f40148s = th;
                            c9529n.f40149t = null;
                            c9529n.f40146q = 2;
                            if (AbstractC9502Z.m15749c(c9532o0, r22, th, c9529n) != enumC2975a) {
                                return enumC2975a;
                            }
                            throw th;
                        }
                        return enumC2975a;
                    }
                    if (i8 != 1) {
                        if (i8 == 2) {
                            Throwable th3 = (Throwable) c9529n.f40148s;
                            AbstractC4759u.m7881Y(obj);
                            throw th3;
                        }
                        if (i8 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c10062a2 = (C10062A) c9529n.f40148s;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            c10062a2.mo5477q();
                            return C0900B.f3255a;
                        } catch (Throwable th4) {
                            th = th4;
                            c10062a2.mo5477q();
                            throw th;
                        }
                    }
                    interfaceC9519i = c9529n.f40149t;
                    c9531o = (C9531o) c9529n.f40148s;
                    try {
                        AbstractC4759u.m7881Y(obj);
                    } catch (Throwable th5) {
                        th = th5;
                        c9532o0 = new C9532o0(th);
                        r22 = c9531o.f40152n;
                        c9529n.f40148s = th;
                        c9529n.f40149t = null;
                        c9529n.f40146q = 2;
                        if (AbstractC9502Z.m15749c(c9532o0, r22, th, c9529n) != enumC2975a) {
                        }
                    }
                    InterfaceC2723j interfaceC2723j = c9529n.f11112n;
                    AbstractC5444k.m9025e(interfaceC2723j);
                    c10062a = new C10062A(interfaceC9519i, interfaceC2723j);
                    r9 = c9531o.f40152n;
                    c9529n.f40148s = c10062a;
                    c9529n.f40149t = null;
                    c9529n.f40146q = 3;
                    if (r9.mo360e(c10062a, null, c9529n) != enumC2975a) {
                        c10062a2 = c10062a;
                        c10062a2.mo5477q();
                        return C0900B.f3255a;
                    }
                    return enumC2975a;
                }
            }
            r9 = c9531o.f40152n;
            c9529n.f40148s = c10062a;
            c9529n.f40149t = null;
            c9529n.f40146q = 3;
            if (r9.mo360e(c10062a, null, c9529n) != enumC2975a) {
            }
            return enumC2975a;
        } catch (Throwable th6) {
            th = th6;
            c10062a2 = c10062a;
            c10062a2.mo5477q();
            throw th;
        }
        c9529n = new C9529n(this, interfaceC2717d);
        Object obj2 = c9529n.f40145p;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c9529n.f40146q;
        if (i8 != 0) {
        }
        InterfaceC2723j interfaceC2723j2 = c9529n.f11112n;
        AbstractC5444k.m9025e(interfaceC2723j2);
        c10062a = new C10062A(interfaceC9519i, interfaceC2723j2);
    }
}
