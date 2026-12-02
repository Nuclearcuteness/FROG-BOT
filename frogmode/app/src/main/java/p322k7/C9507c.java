package p322k7;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p313j7.C8959q;
import p313j7.EnumC8943a;
import p313j7.InterfaceC8960r;
import p331l7.AbstractC10075g;

/* renamed from: k7.c */
/* loaded from: classes.dex */
public final class C9507c extends C9511e {

    /* renamed from: q */
    public final AbstractC3103i f40101q;

    /* JADX WARN: Multi-variable type inference failed */
    public C9507c(InterfaceC5044e interfaceC5044e, InterfaceC2723j interfaceC2723j, int i8, EnumC8943a enumC8943a) {
        super(interfaceC5044e, interfaceC2723j, i8, enumC8943a);
        this.f40101q = (AbstractC3103i) interfaceC5044e;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // p322k7.C9511e, p331l7.AbstractC10075g
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15765d(InterfaceC8960r interfaceC8960r, InterfaceC2717d interfaceC2717d) {
        C9505b c9505b;
        int i8;
        if (interfaceC2717d instanceof C9505b) {
            c9505b = (C9505b) interfaceC2717d;
            int i9 = c9505b.f40096s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9505b.f40096s = i9 - Integer.MIN_VALUE;
                Object obj = c9505b.f40094q;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c9505b.f40096s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c9505b.f40093p = interfaceC8960r;
                    c9505b.f40096s = 1;
                    if (super.mo15765d(interfaceC8960r, c9505b) == obj2) {
                        return obj2;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC8960r = c9505b.f40093p;
                    AbstractC4759u.m7881Y(obj);
                }
                if (((C8959q) interfaceC8960r).f37523p.m14947x()) {
                    throw new IllegalStateException("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
                }
                return C0900B.f3255a;
            }
        }
        c9505b = new C9505b(this, (AbstractC3097c) interfaceC2717d);
        Object obj3 = c9505b.f40094q;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c9505b.f40096s;
        if (i8 != 0) {
        }
        if (((C8959q) interfaceC8960r).f37523p.m14947x()) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.e] */
    @Override // p322k7.C9511e, p331l7.AbstractC10075g
    /* renamed from: e */
    public final AbstractC10075g mo15766e(InterfaceC2723j interfaceC2723j, int i8, EnumC8943a enumC8943a) {
        return new C9507c(this.f40101q, interfaceC2723j, i8, enumC8943a);
    }
}
