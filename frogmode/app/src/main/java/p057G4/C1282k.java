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
import p414v7.C11574S;
import p414v7.InterfaceC11625z;

/* renamed from: G4.k */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1282k implements InterfaceC11625z {
    public static final int $stable;
    public static final C1282k INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C1282k c1282k = new C1282k();
        INSTANCE = c1282k;
        $stable = 8;
        C11574S c11574s = new C11574S("credential", c1282k, 2);
        c11574s.m18855m("iv", false);
        c11574s.m18855m("ciphertext", false);
        descriptor = c11574s;
    }

    private C1282k() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C1274d c1274d = C1274d.f4394a;
        return new KSerializer[]{c1274d, c1274d};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C1284m deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        C3591m c3591m = null;
        C3591m c3591m2 = null;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                c3591m = (C3591m) mo15789a.mo16095u(serialDescriptor, 0, C1274d.f4394a, c3591m);
                i8 |= 1;
            } else {
                if (mo18536n != 1) {
                    throw new C10809e(mo18536n);
                }
                c3591m2 = (C3591m) mo15789a.mo16095u(serialDescriptor, 1, C1274d.f4394a, c3591m2);
                i8 |= 2;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C1284m(i8, c3591m, c3591m2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C1284m c1284m) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c1284m, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        C1274d c1274d = C1274d.f4394a;
        mo15800a.mo16154i(serialDescriptor, 0, c1274d, c1284m.f4402a);
        mo15800a.mo16154i(serialDescriptor, 1, c1274d, c1284m.f4403b);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
