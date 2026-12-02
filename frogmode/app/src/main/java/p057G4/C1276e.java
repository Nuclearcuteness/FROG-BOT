package p057G4;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p136P7.C3591m;
import p195W6.AbstractC5444k;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11561E;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: G4.e */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1276e implements InterfaceC11625z {
    public static final int $stable;
    public static final C1276e INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C1276e c1276e = new C1276e();
        INSTANCE = c1276e;
        $stable = 8;
        C11574S c11574s = new C11574S("commit", c1276e, 3);
        c11574s.m18855m("v", true);
        c11574s.m18855m("svc", false);
        c11574s.m18855m("commit", false);
        descriptor = c11574s;
    }

    private C1276e() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{C11561E.f49173a, C11589d0.f49223a, C1274d.f4394a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C1278g deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        C3591m c3591m = null;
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
                str = mo15789a.mo16089i(serialDescriptor, 1);
                i8 |= 2;
            } else {
                if (mo18536n != 2) {
                    throw new C10809e(mo18536n);
                }
                c3591m = (C3591m) mo15789a.mo16095u(serialDescriptor, 2, C1274d.f4394a, c3591m);
                i8 |= 4;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C1278g(i8, i9, str, c3591m);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C1278g c1278g) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c1278g, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        int i8 = c1278g.f4398a;
        if (mo16156n || i8 != 1) {
            mo15800a.mo16158r(0, i8, serialDescriptor);
        }
        mo15800a.mo16149E(serialDescriptor, 1, c1278g.f4399b);
        mo15800a.mo16154i(serialDescriptor, 2, C1274d.f4394a, c1278g.f4400c);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
