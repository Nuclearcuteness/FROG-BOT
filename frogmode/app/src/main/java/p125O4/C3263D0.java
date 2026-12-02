package p125O4;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p322k7.InterfaceC9519i;

/* renamed from: O4.D0 */
/* loaded from: classes3.dex */
public final class C3263D0 implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ int f11781m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC9519i f11782n;

    /* renamed from: o */
    public final /* synthetic */ String f11783o;

    public /* synthetic */ C3263D0(InterfaceC9519i interfaceC9519i, String str, int i8) {
        this.f11781m = i8;
        this.f11782n = interfaceC9519i;
        this.f11783o = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        C3259C0 c3259c0;
        int i8;
        boolean z8;
        Boolean valueOf;
        C3311P0 c3311p0;
        int i9;
        Object obj2;
        switch (this.f11781m) {
            case 0:
                if (interfaceC2717d instanceof C3259C0) {
                    c3259c0 = (C3259C0) interfaceC2717d;
                    int i10 = c3259c0.f11763q;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c3259c0.f11763q = i10 - Integer.MIN_VALUE;
                        Object obj3 = c3259c0.f11762p;
                        EnumC2975a enumC2975a = EnumC2975a.f10724m;
                        i8 = c3259c0.f11763q;
                        if (i8 != 0) {
                            AbstractC4759u.m7881Y(obj3);
                            List list = (List) obj;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    if (AbstractC5444k.m9023c(((C3374e0) it.next()).f12175a, this.f11783o)) {
                                        z8 = false;
                                        valueOf = Boolean.valueOf(z8);
                                        c3259c0.f11763q = 1;
                                        if (this.f11782n.mo2j(valueOf, c3259c0) == enumC2975a) {
                                            return enumC2975a;
                                        }
                                    }
                                }
                            }
                            z8 = true;
                            valueOf = Boolean.valueOf(z8);
                            c3259c0.f11763q = 1;
                            if (this.f11782n.mo2j(valueOf, c3259c0) == enumC2975a) {
                            }
                        } else {
                            if (i8 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj3);
                        }
                        return C0900B.f3255a;
                    }
                }
                c3259c0 = new C3259C0(this, interfaceC2717d);
                Object obj32 = c3259c0.f11762p;
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                i8 = c3259c0.f11763q;
                if (i8 != 0) {
                }
                return C0900B.f3255a;
            default:
                if (interfaceC2717d instanceof C3311P0) {
                    c3311p0 = (C3311P0) interfaceC2717d;
                    int i11 = c3311p0.f11915q;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c3311p0.f11915q = i11 - Integer.MIN_VALUE;
                        Object obj4 = c3311p0.f11914p;
                        EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                        i9 = c3311p0.f11915q;
                        if (i9 != 0) {
                            AbstractC4759u.m7881Y(obj4);
                            Iterator it2 = ((List) obj).iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    obj2 = it2.next();
                                    if (AbstractC5444k.m9023c(((C3374e0) obj2).f12175a, this.f11783o)) {
                                    }
                                } else {
                                    obj2 = null;
                                }
                            }
                            if (obj2 != null) {
                                c3311p0.f11915q = 1;
                                if (this.f11782n.mo2j(obj2, c3311p0) == enumC2975a3) {
                                    return enumC2975a3;
                                }
                            }
                        } else {
                            if (i9 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj4);
                        }
                        return C0900B.f3255a;
                    }
                }
                c3311p0 = new C3311P0(this, interfaceC2717d);
                Object obj42 = c3311p0.f11914p;
                EnumC2975a enumC2975a32 = EnumC2975a.f10724m;
                i9 = c3311p0.f11915q;
                if (i9 != 0) {
                }
                return C0900B.f3255a;
        }
    }
}
