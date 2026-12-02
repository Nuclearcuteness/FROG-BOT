package p000A;

import java.util.ArrayList;
import p009B0.C0309z;
import p041E6.C0900B;
import p062H0.AbstractC1382g;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p154S.AbstractC4030w;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.C5457x;
import p210Y3.AbstractC5746c;
import p210Y3.InterfaceC5752i;
import p247c4.C6510s;
import p293h7.InterfaceC7631D;
import p322k7.C9480C;
import p322k7.C9490M;
import p322k7.C9538u;
import p322k7.C9543z;
import p322k7.InterfaceC9519i;
import p331l7.C10069a;
import p443z1.C12348p;

/* renamed from: A.d */
/* loaded from: classes.dex */
public final class C0003d implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ int f2m;

    /* renamed from: n */
    public final /* synthetic */ Object f3n;

    /* renamed from: o */
    public final /* synthetic */ Object f4o;

    public /* synthetic */ C0003d(Object obj, int i8, Object obj2) {
        this.f2m = i8;
        this.f3n = obj;
        this.f4o = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0177  */
    /* JADX WARN: Type inference failed for: r2v17, types: [M6.i, V6.e] */
    /* JADX WARN: Type inference failed for: r9v34, types: [V6.e, java.lang.Object] */
    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        C9538u c9538u;
        int i8;
        Throwable th;
        C0003d c0003d;
        C9543z c9543z;
        int i9;
        boolean z8;
        Object obj2;
        Object obj3;
        C0003d c0003d2;
        C9480C c9480c;
        Object obj4;
        int i10;
        C0003d c0003d3;
        C9490M c9490m;
        EnumC2975a enumC2975a;
        int i11;
        Object obj5;
        InterfaceC9519i interfaceC9519i;
        switch (this.f2m) {
            case 0:
                InterfaceC0011l interfaceC0011l = (InterfaceC0011l) obj;
                boolean z9 = interfaceC0011l instanceof C0001b;
                ArrayList arrayList = (ArrayList) this.f3n;
                if (z9) {
                    arrayList.add(interfaceC0011l);
                } else if (interfaceC0011l instanceof C0002c) {
                    arrayList.remove(((C0002c) interfaceC0011l).m1a());
                } else if (interfaceC0011l instanceof C0000a) {
                    arrayList.remove(((C0000a) interfaceC0011l).m0a());
                }
                ((InterfaceC5122Z) this.f4o).setValue(Boolean.valueOf(!arrayList.isEmpty()));
                return C0900B.f3255a;
            case 1:
                InterfaceC0011l interfaceC0011l2 = (InterfaceC0011l) obj;
                boolean z10 = interfaceC0011l2 instanceof InterfaceC0017r;
                AbstractC4030w abstractC4030w = (AbstractC4030w) this.f3n;
                if (!z10) {
                    C0309z c0309z = abstractC4030w.f14799E;
                    if (c0309z == null) {
                        c0309z = new C0309z(abstractC4030w.f14798D, abstractC4030w.f14795A);
                        AbstractC1382g.m3009j(abstractC4030w);
                        abstractC4030w.f14799E = c0309z;
                    }
                    c0309z.m771k(interfaceC0011l2, (InterfaceC7631D) this.f4o);
                } else if (abstractC4030w.f14802H) {
                    abstractC4030w.m7205A0((InterfaceC0017r) interfaceC0011l2);
                } else {
                    abstractC4030w.f14803I.m17454a(interfaceC0011l2);
                }
                return C0900B.f3255a;
            case 2:
                ((InterfaceC5752i) this.f3n).mo8153a((C6510s) this.f4o, (AbstractC5746c) obj);
                return C0900B.f3255a;
            case 3:
                if (interfaceC2717d instanceof C9538u) {
                    c9538u = (C9538u) interfaceC2717d;
                    int i12 = c9538u.f40177s;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        c9538u.f40177s = i12 - Integer.MIN_VALUE;
                        Object obj6 = c9538u.f40175q;
                        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                        i8 = c9538u.f40177s;
                        if (i8 != 0) {
                            AbstractC4759u.m7881Y(obj6);
                            try {
                                InterfaceC9519i interfaceC9519i2 = (InterfaceC9519i) this.f3n;
                                try {
                                    c9538u.f40174p = this;
                                    c9538u.f40177s = 1;
                                    if (interfaceC9519i2.mo2j(obj, c9538u) == enumC2975a2) {
                                        return enumC2975a2;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    c0003d = this;
                                    ((C5457x) c0003d.f4o).f22113m = th;
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            if (i8 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            c0003d = c9538u.f40174p;
                            try {
                                AbstractC4759u.m7881Y(obj6);
                            } catch (Throwable th4) {
                                th = th4;
                                ((C5457x) c0003d.f4o).f22113m = th;
                                throw th;
                            }
                        }
                        return C0900B.f3255a;
                    }
                }
                c9538u = new C9538u(this, interfaceC2717d);
                Object obj62 = c9538u.f40175q;
                EnumC2975a enumC2975a22 = EnumC2975a.f10724m;
                i8 = c9538u.f40177s;
                if (i8 != 0) {
                }
                return C0900B.f3255a;
            case 4:
                if (interfaceC2717d instanceof C9543z) {
                    c9543z = (C9543z) interfaceC2717d;
                    int i13 = c9543z.f40199r;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        c9543z.f40199r = i13 - Integer.MIN_VALUE;
                        Object obj7 = c9543z.f40198q;
                        EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                        i9 = c9543z.f40199r;
                        z8 = true;
                        if (i9 != 0) {
                            AbstractC4759u.m7881Y(obj7);
                            c9543z.f40197p = this;
                            c9543z.f40201t = obj;
                            c9543z.f40199r = 1;
                            Object mo3i = ((C12348p) this.f3n).mo3i(obj, c9543z);
                            if (mo3i == enumC2975a3) {
                                return enumC2975a3;
                            }
                            obj2 = mo3i;
                            obj3 = obj;
                            c0003d2 = this;
                        } else {
                            if (i9 != 1) {
                                if (i9 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                c0003d2 = c9543z.f40197p;
                                AbstractC4759u.m7881Y(obj7);
                                if (z8) {
                                    return C0900B.f3255a;
                                }
                                throw new C10069a(c0003d2);
                            }
                            Object obj8 = c9543z.f40201t;
                            C0003d c0003d4 = c9543z.f40197p;
                            AbstractC4759u.m7881Y(obj7);
                            obj3 = obj8;
                            c0003d2 = c0003d4;
                            obj2 = obj7;
                        }
                        if (((Boolean) obj2).booleanValue()) {
                            z8 = false;
                        } else {
                            InterfaceC9519i interfaceC9519i3 = (InterfaceC9519i) c0003d2.f4o;
                            c9543z.f40197p = c0003d2;
                            c9543z.f40201t = null;
                            c9543z.f40199r = 2;
                            if (interfaceC9519i3.mo2j(obj3, c9543z) == enumC2975a3) {
                                return enumC2975a3;
                            }
                        }
                        if (z8) {
                        }
                    }
                }
                c9543z = new C9543z(this, interfaceC2717d);
                Object obj72 = c9543z.f40198q;
                EnumC2975a enumC2975a32 = EnumC2975a.f10724m;
                i9 = c9543z.f40199r;
                z8 = true;
                if (i9 != 0) {
                }
                if (((Boolean) obj2).booleanValue()) {
                }
                if (z8) {
                }
            case 5:
                if (interfaceC2717d instanceof C9480C) {
                    c9480c = (C9480C) interfaceC2717d;
                    int i14 = c9480c.f40010r;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        c9480c.f40010r = i14 - Integer.MIN_VALUE;
                        obj4 = c9480c.f40009q;
                        EnumC2975a enumC2975a4 = EnumC2975a.f10724m;
                        i10 = c9480c.f40010r;
                        if (i10 != 0) {
                            AbstractC4759u.m7881Y(obj4);
                            c9480c.f40008p = this;
                            c9480c.f40012t = obj;
                            c9480c.f40010r = 1;
                            obj4 = this.f3n.mo3i(obj, c9480c);
                            if (obj4 == enumC2975a4) {
                                return enumC2975a4;
                            }
                            c0003d3 = this;
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            obj = c9480c.f40012t;
                            c0003d3 = c9480c.f40008p;
                            AbstractC4759u.m7881Y(obj4);
                        }
                        if (((Boolean) obj4).booleanValue()) {
                            return C0900B.f3255a;
                        }
                        ((C5457x) c0003d3.f4o).f22113m = obj;
                        throw new C10069a(c0003d3);
                    }
                }
                c9480c = new C9480C(this, interfaceC2717d);
                obj4 = c9480c.f40009q;
                EnumC2975a enumC2975a42 = EnumC2975a.f10724m;
                i10 = c9480c.f40010r;
                if (i10 != 0) {
                }
                if (((Boolean) obj4).booleanValue()) {
                }
            default:
                if (interfaceC2717d instanceof C9490M) {
                    c9490m = (C9490M) interfaceC2717d;
                    int i15 = c9490m.f40050q;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        c9490m.f40050q = i15 - Integer.MIN_VALUE;
                        Object obj9 = c9490m.f40049p;
                        enumC2975a = EnumC2975a.f10724m;
                        i11 = c9490m.f40050q;
                        if (i11 != 0) {
                            AbstractC4759u.m7881Y(obj9);
                            c9490m.f40052s = obj;
                            InterfaceC9519i interfaceC9519i4 = (InterfaceC9519i) this.f3n;
                            c9490m.f40053t = interfaceC9519i4;
                            c9490m.f40050q = 1;
                            if (((AbstractC3103i) this.f4o).mo3i(obj, c9490m) == enumC2975a) {
                                return enumC2975a;
                            }
                            obj5 = obj;
                            interfaceC9519i = interfaceC9519i4;
                        } else {
                            if (i11 != 1) {
                                if (i11 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                AbstractC4759u.m7881Y(obj9);
                                return C0900B.f3255a;
                            }
                            interfaceC9519i = c9490m.f40053t;
                            obj5 = c9490m.f40052s;
                            AbstractC4759u.m7881Y(obj9);
                        }
                        c9490m.f40052s = null;
                        c9490m.f40053t = null;
                        c9490m.f40050q = 2;
                        if (interfaceC9519i.mo2j(obj5, c9490m) == enumC2975a) {
                            return enumC2975a;
                        }
                        return C0900B.f3255a;
                    }
                }
                c9490m = new C9490M(this, interfaceC2717d);
                Object obj92 = c9490m.f40049p;
                enumC2975a = EnumC2975a.f10724m;
                i11 = c9490m.f40050q;
                if (i11 != 0) {
                }
                c9490m.f40052s = null;
                c9490m.f40053t = null;
                c9490m.f40050q = 2;
                if (interfaceC9519i.mo2j(obj5, c9490m) == enumC2975a) {
                }
                return C0900B.f3255a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0003d(InterfaceC9519i interfaceC9519i, InterfaceC5044e interfaceC5044e) {
        this.f2m = 6;
        this.f3n = interfaceC9519i;
        this.f4o = (AbstractC3103i) interfaceC5044e;
    }
}
