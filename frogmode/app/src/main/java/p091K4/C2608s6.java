package p091K4;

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

/* renamed from: K4.s6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2608s6 implements InterfaceC11625z {
    public static final int $stable;
    public static final C2608s6 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2608s6 c2608s6 = new C2608s6();
        INSTANCE = c2608s6;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.KartoonsParser.Link", c2608s6, 2);
        c11574s.m18855m("name", true);
        c11574s.m18855m("url", true);
        descriptor = c11574s;
    }

    private C2608s6() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11589d0, c11589d0};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2636u6 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        String str2 = null;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                str = mo15789a.mo16089i(serialDescriptor, 0);
                i8 |= 1;
            } else {
                if (mo18536n != 1) {
                    throw new C10809e(mo18536n);
                }
                str2 = mo15789a.mo16089i(serialDescriptor, 1);
                i8 |= 2;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2636u6(str, i8, str2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2636u6 c2636u6) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2636u6, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        String str = c2636u6.f9458a;
        if (mo16156n || !AbstractC5444k.m9023c(str, "")) {
            mo15800a.mo16149E(serialDescriptor, 0, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 1);
        String str2 = c2636u6.f9459b;
        if (mo16156n2 || !AbstractC5444k.m9023c(str2, "")) {
            mo15800a.mo16149E(serialDescriptor, 1, str2);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
