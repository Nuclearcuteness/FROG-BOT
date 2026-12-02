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
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: K4.u8 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2638u8 implements InterfaceC11625z {
    public static final int $stable;
    public static final C2638u8 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2638u8 c2638u8 = new C2638u8();
        INSTANCE = c2638u8;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.MalAnimeNode", c2638u8, 3);
        c11574s.m18855m("id", false);
        c11574s.m18855m("title", true);
        c11574s.m18855m("num_episodes", true);
        descriptor = c11574s;
    }

    private C2638u8() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11561E c11561e = C11561E.f49173a;
        return new KSerializer[]{c11561e, C11589d0.f49223a, AbstractC10108l.m16126e0(c11561e)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2666w8 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        Integer num = null;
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
                num = (Integer) mo15789a.mo16093q(serialDescriptor, 2, C11561E.f49173a, num);
                i8 |= 4;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2666w8(i8, i9, str, num);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2666w8 c2666w8) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2666w8, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16158r(0, c2666w8.f9540a, serialDescriptor);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 1);
        String str = c2666w8.f9541b;
        if (mo16156n || !AbstractC5444k.m9023c(str, "")) {
            mo15800a.mo16149E(serialDescriptor, 1, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 2);
        Integer num = c2666w8.f9542c;
        if (mo16156n2 || num != null) {
            mo15800a.mo16150F(serialDescriptor, 2, C11561E.f49173a, num);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
