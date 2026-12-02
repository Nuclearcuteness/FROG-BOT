package p057G4;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p136P7.C3591m;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11561E;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: G4.o */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1286o implements InterfaceC11625z {
    public static final int $stable;
    public static final C1286o INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C1286o c1286o = new C1286o();
        INSTANCE = c1286o;
        $stable = 8;
        C11574S c11574s = new C11574S("hello", c1286o, 5);
        c11574s.m18855m("v", true);
        c11574s.m18855m("key", false);
        c11574s.m18855m("nonce", false);
        c11574s.m18855m("label", false);
        c11574s.m18855m("challenge", true);
        descriptor = c11574s;
    }

    private C1286o() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        KSerializer m16126e0 = AbstractC10108l.m16126e0(c11589d0);
        C1274d c1274d = C1274d.f4394a;
        return new KSerializer[]{C11561E.f49173a, c1274d, c1274d, c11589d0, m16126e0};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C1288q deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        C3591m c3591m = null;
        C3591m c3591m2 = null;
        String str = null;
        String str2 = null;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                i9 = mo15789a.mo16096w(serialDescriptor, 0);
                i8 |= 1;
            } else if (mo18536n == 1) {
                c3591m = (C3591m) mo15789a.mo16095u(serialDescriptor, 1, C1274d.f4394a, c3591m);
                i8 |= 2;
            } else if (mo18536n == 2) {
                c3591m2 = (C3591m) mo15789a.mo16095u(serialDescriptor, 2, C1274d.f4394a, c3591m2);
                i8 |= 4;
            } else if (mo18536n == 3) {
                str = mo15789a.mo16089i(serialDescriptor, 3);
                i8 |= 8;
            } else {
                if (mo18536n != 4) {
                    throw new C10809e(mo18536n);
                }
                str2 = (String) mo15789a.mo16093q(serialDescriptor, 4, C11589d0.f49223a, str2);
                i8 |= 16;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C1288q(i8, i9, c3591m, c3591m2, str, str2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C1288q c1288q) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c1288q, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        int i8 = c1288q.f4407a;
        if (mo16156n || i8 != 1) {
            mo15800a.mo16158r(0, i8, serialDescriptor);
        }
        C1274d c1274d = C1274d.f4394a;
        mo15800a.mo16154i(serialDescriptor, 1, c1274d, c1288q.f4408b);
        mo15800a.mo16154i(serialDescriptor, 2, c1274d, c1288q.f4409c);
        mo15800a.mo16149E(serialDescriptor, 3, c1288q.f4410d);
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 4);
        String str = c1288q.f4411e;
        if (mo16156n2 || str != null) {
            mo15800a.mo16150F(serialDescriptor, 4, C11589d0.f49223a, str);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
