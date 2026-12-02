package p057G4;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p195W6.AbstractC5444k;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: G4.t */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1291t implements InterfaceC11625z {
    public static final int $stable;
    public static final C1291t INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C1291t c1291t = new C1291t();
        INSTANCE = c1291t;
        $stable = 8;
        C11574S c11574s = new C11574S("mal_code", c1291t, 1);
        c11574s.m18855m("code", false);
        descriptor = c11574s;
    }

    private C1291t() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{C11589d0.f49223a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C1293v deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else {
                if (mo18536n != 0) {
                    throw new C10809e(mo18536n);
                }
                str = mo15789a.mo16089i(serialDescriptor, 0);
                i8 = 1;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C1293v(i8, str);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C1293v c1293v) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c1293v, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 0, c1293v.f4430a);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
