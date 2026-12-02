package p091K4;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11561E;
import p414v7.C11574S;
import p414v7.InterfaceC11625z;

/* renamed from: K4.W7 */
/* loaded from: classes.dex */
public final /* synthetic */ class C2305W7 implements InterfaceC11625z {
    public static final int $stable;
    public static final C2305W7 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2305W7 c2305w7 = new C2305W7();
        INSTANCE = c2305w7;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.KonohaIds", c2305w7, 2);
        c11574s.m18855m("anilist", true);
        c11574s.m18855m("mal", true);
        descriptor = c11574s;
    }

    private C2305W7() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11561E c11561e = C11561E.f49173a;
        return new KSerializer[]{AbstractC10108l.m16126e0(c11561e), AbstractC10108l.m16126e0(c11561e)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2331Y7 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        Integer num = null;
        Integer num2 = null;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                num = (Integer) mo15789a.mo16093q(serialDescriptor, 0, C11561E.f49173a, num);
                i8 |= 1;
            } else {
                if (mo18536n != 1) {
                    throw new C10809e(mo18536n);
                }
                num2 = (Integer) mo15789a.mo16093q(serialDescriptor, 1, C11561E.f49173a, num2);
                i8 |= 2;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2331Y7(i8, num, num2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2331Y7 c2331y7) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2331y7, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        Integer num = c2331y7.f8410a;
        if (mo16156n || num != null) {
            mo15800a.mo16150F(serialDescriptor, 0, C11561E.f49173a, num);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 1);
        Integer num2 = c2331y7.f8411b;
        if (mo16156n2 || num2 != null) {
            mo15800a.mo16150F(serialDescriptor, 1, C11561E.f49173a, num2);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
