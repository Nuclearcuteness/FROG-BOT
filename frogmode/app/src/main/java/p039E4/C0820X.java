package p039E4;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import p195W6.AbstractC5444k;
import p383r7.C10809e;
import p406u7.InterfaceC11321a;
import p406u7.InterfaceC11322b;
import p414v7.AbstractC11572P;
import p414v7.C11561E;
import p414v7.C11574S;
import p414v7.C11616r;
import p414v7.InterfaceC11625z;

/* renamed from: E4.X */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0820X implements InterfaceC11625z {
    public static final int $stable;
    public static final C0820X INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C0820X c0820x = new C0820X();
        INSTANCE = c0820x;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.library.RemoteListScore", c0820x, 2);
        c11574s.m18855m("anilistId", false);
        c11574s.m18855m("score", false);
        descriptor = c11574s;
    }

    private C0820X() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{C11561E.f49173a, C11616r.f49266a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C0822Z deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        double d8 = 0.0d;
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
            } else {
                if (mo18536n != 1) {
                    throw new C10809e(mo18536n);
                }
                d8 = mo15789a.mo16094s(serialDescriptor, 1);
                i8 |= 2;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C0822Z(d8, i8, i9);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C0822Z c0822z) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c0822z, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16158r(0, c0822z.f2968a, serialDescriptor);
        mo15800a.mo16160v(serialDescriptor, 1, c0822z.f2969b);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
