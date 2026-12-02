package p322k7;

import java.io.Serializable;
import p000A.C0003d;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p174U3.AbstractC4759u;
import p174U3.C4751m;
import p195W6.AbstractC5444k;
import p210Y3.C5755l;
import p331l7.C10062A;
import p331l7.C10069a;
import p443z1.C12347o;
import p443z1.C12348p;

/* renamed from: k7.q */
/* loaded from: classes.dex */
public final class C9534q implements InterfaceC9517h {

    /* renamed from: m */
    public final /* synthetic */ int f40160m;

    /* renamed from: n */
    public final /* synthetic */ Object f40161n;

    /* renamed from: o */
    public final /* synthetic */ Object f40162o;

    public /* synthetic */ C9534q(Object obj, int i8, Object obj2) {
        this.f40160m = i8;
        this.f40161n = obj;
        this.f40162o = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x013a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x00df -> B:42:0x00e2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x00f1 -> B:45:0x00ee). Please report as a decompilation issue!!! */
    @Override // p322k7.InterfaceC9517h
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5838b(InterfaceC9519i interfaceC9519i, InterfaceC2717d interfaceC2717d) {
        C9533p c9533p;
        int i8;
        Throwable th;
        C10062A c10062a;
        C9534q c9534q;
        InterfaceC9519i interfaceC9519i2;
        C9539v c9539v;
        int i9;
        long j8;
        C9534q c9534q2;
        C9534q c9534q3;
        InterfaceC9519i interfaceC9519i3;
        Throwable th2;
        Serializable m15752f;
        C9542y c9542y;
        int i10;
        C0003d c0003d;
        switch (this.f40160m) {
            case 0:
                if (interfaceC2717d instanceof C9533p) {
                    c9533p = (C9533p) interfaceC2717d;
                    int i11 = c9533p.f40155q;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c9533p.f40155q = i11 - Integer.MIN_VALUE;
                        Object obj = c9533p.f40154p;
                        EnumC2975a enumC2975a = EnumC2975a.f10724m;
                        i8 = c9533p.f40155q;
                        if (i8 != 0) {
                            AbstractC4759u.m7881Y(obj);
                            InterfaceC2723j interfaceC2723j = c9533p.f11112n;
                            AbstractC5444k.m9025e(interfaceC2723j);
                            C10062A c10062a2 = new C10062A(interfaceC9519i, interfaceC2723j);
                            try {
                                C12347o c12347o = (C12347o) this.f40161n;
                                c9533p.f40157s = this;
                                c9533p.f40158t = interfaceC9519i;
                                c9533p.f40159u = c10062a2;
                                c9533p.f40155q = 1;
                                if (c12347o.mo3i(c10062a2, c9533p) == enumC2975a) {
                                    return enumC2975a;
                                }
                                c9534q = this;
                                interfaceC9519i2 = interfaceC9519i;
                                c10062a = c10062a2;
                            } catch (Throwable th3) {
                                th = th3;
                                c10062a = c10062a2;
                                c10062a.mo5477q();
                                throw th;
                            }
                        } else {
                            if (i8 != 1) {
                                if (i8 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                AbstractC4759u.m7881Y(obj);
                                return C0900B.f3255a;
                            }
                            c10062a = c9533p.f40159u;
                            interfaceC9519i2 = c9533p.f40158t;
                            c9534q = c9533p.f40157s;
                            try {
                                AbstractC4759u.m7881Y(obj);
                            } catch (Throwable th4) {
                                th = th4;
                                c10062a.mo5477q();
                                throw th;
                            }
                        }
                        c10062a.mo5477q();
                        C9528m0 c9528m0 = (C9528m0) c9534q.f40162o;
                        c9533p.f40157s = null;
                        c9533p.f40158t = null;
                        c9533p.f40159u = null;
                        c9533p.f40155q = 2;
                        c9528m0.mo5838b(interfaceC9519i2, c9533p);
                        return enumC2975a;
                    }
                }
                c9533p = new C9533p(this, interfaceC2717d);
                Object obj2 = c9533p.f40154p;
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                i8 = c9533p.f40155q;
                if (i8 != 0) {
                }
                c10062a.mo5477q();
                C9528m0 c9528m02 = (C9528m0) c9534q.f40162o;
                c9533p.f40157s = null;
                c9533p.f40158t = null;
                c9533p.f40159u = null;
                c9533p.f40155q = 2;
                c9528m02.mo5838b(interfaceC9519i2, c9533p);
                return enumC2975a2;
            case 1:
                if (interfaceC2717d instanceof C9539v) {
                    c9539v = (C9539v) interfaceC2717d;
                    int i12 = c9539v.f40179q;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        c9539v.f40179q = i12 - Integer.MIN_VALUE;
                        Object obj3 = c9539v.f40178p;
                        EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                        i9 = c9539v.f40179q;
                        if (i9 != 0) {
                            AbstractC4759u.m7881Y(obj3);
                            j8 = 0;
                            c9534q2 = this;
                            C5755l c5755l = (C5755l) c9534q2.f40161n;
                            c9539v.f40181s = c9534q2;
                            c9539v.f40182t = interfaceC9519i;
                            c9539v.f40183u = null;
                            c9539v.f40184v = j8;
                            c9539v.f40179q = 1;
                            m15752f = AbstractC9502Z.m15752f(c5755l, interfaceC9519i, c9539v);
                            if (m15752f != enumC2975a3) {
                            }
                        } else if (i9 == 1) {
                            j8 = c9539v.f40184v;
                            interfaceC9519i = c9539v.f40182t;
                            C9534q c9534q4 = c9539v.f40181s;
                            AbstractC4759u.m7881Y(obj3);
                            c9534q3 = c9534q4;
                            interfaceC9519i3 = interfaceC9519i;
                            th2 = (Throwable) obj3;
                            if (th2 == null) {
                            }
                        } else {
                            if (i9 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            j8 = c9539v.f40184v;
                            th2 = c9539v.f40183u;
                            interfaceC9519i3 = c9539v.f40182t;
                            c9534q3 = c9539v.f40181s;
                            AbstractC4759u.m7881Y(obj3);
                            if (!((Boolean) obj3).booleanValue()) {
                                j8++;
                                boolean z8 = true;
                                c9534q2 = c9534q3;
                                if (z8) {
                                    return C0900B.f3255a;
                                }
                                interfaceC9519i = interfaceC9519i3;
                                C5755l c5755l2 = (C5755l) c9534q2.f40161n;
                                c9539v.f40181s = c9534q2;
                                c9539v.f40182t = interfaceC9519i;
                                c9539v.f40183u = null;
                                c9539v.f40184v = j8;
                                c9539v.f40179q = 1;
                                m15752f = AbstractC9502Z.m15752f(c5755l2, interfaceC9519i, c9539v);
                                if (m15752f != enumC2975a3) {
                                    return enumC2975a3;
                                }
                                c9534q3 = c9534q2;
                                obj3 = m15752f;
                                interfaceC9519i3 = interfaceC9519i;
                                th2 = (Throwable) obj3;
                                if (th2 == null) {
                                    C4751m c4751m = (C4751m) c9534q3.f40162o;
                                    Long l8 = new Long(j8);
                                    c9539v.f40181s = c9534q3;
                                    c9539v.f40182t = interfaceC9519i3;
                                    c9539v.f40183u = th2;
                                    c9539v.f40184v = j8;
                                    c9539v.f40179q = 2;
                                    obj3 = c4751m.mo358l(interfaceC9519i3, th2, l8, c9539v);
                                    if (obj3 == enumC2975a3) {
                                        return enumC2975a3;
                                    }
                                    if (!((Boolean) obj3).booleanValue()) {
                                        throw th2;
                                    }
                                } else {
                                    z8 = false;
                                    c9534q2 = c9534q3;
                                    if (z8) {
                                    }
                                }
                            }
                        }
                    }
                }
                c9539v = new C9539v(this, interfaceC2717d);
                Object obj32 = c9539v.f40178p;
                EnumC2975a enumC2975a32 = EnumC2975a.f10724m;
                i9 = c9539v.f40179q;
                if (i9 != 0) {
                }
            default:
                if (interfaceC2717d instanceof C9542y) {
                    c9542y = (C9542y) interfaceC2717d;
                    int i13 = c9542y.f40194q;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        c9542y.f40194q = i13 - Integer.MIN_VALUE;
                        Object obj4 = c9542y.f40193p;
                        EnumC2975a enumC2975a4 = EnumC2975a.f10724m;
                        i10 = c9542y.f40194q;
                        if (i10 != 0) {
                            AbstractC4759u.m7881Y(obj4);
                            C9534q c9534q5 = (C9534q) this.f40161n;
                            C0003d c0003d2 = new C0003d((C12348p) this.f40162o, 4, interfaceC9519i);
                            try {
                                c9542y.f40196s = c0003d2;
                                c9542y.f40194q = 1;
                                if (c9534q5.mo5838b(c0003d2, c9542y) == enumC2975a4) {
                                    return enumC2975a4;
                                }
                            } catch (C10069a e3) {
                                e = e3;
                                c0003d = c0003d2;
                                if (e.f43190m != c0003d) {
                                    throw e;
                                }
                                return C0900B.f3255a;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c0003d = c9542y.f40196s;
                            try {
                                AbstractC4759u.m7881Y(obj4);
                            } catch (C10069a e8) {
                                e = e8;
                                if (e.f43190m != c0003d) {
                                }
                                return C0900B.f3255a;
                            }
                        }
                        return C0900B.f3255a;
                    }
                }
                c9542y = new C9542y(this, interfaceC2717d);
                Object obj42 = c9542y.f40193p;
                EnumC2975a enumC2975a42 = EnumC2975a.f10724m;
                i10 = c9542y.f40194q;
                if (i10 != 0) {
                }
                return C0900B.f3255a;
        }
    }
}
