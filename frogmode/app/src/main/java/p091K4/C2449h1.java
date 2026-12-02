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

/* renamed from: K4.h1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2449h1 implements InterfaceC11625z {
    public static final int $stable;
    public static final C2449h1 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2449h1 c2449h1 = new C2449h1();
        INSTANCE = c2449h1;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.AniSkipRelationRule", c2449h1, 5);
        c11574s.m18855m("fromStart", false);
        c11574s.m18855m("fromEnd", false);
        c11574s.m18855m("toMalId", false);
        c11574s.m18855m("toStart", false);
        c11574s.m18855m("toEnd", false);
        descriptor = c11574s;
    }

    private C2449h1() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11561E c11561e = C11561E.f49173a;
        return new KSerializer[]{c11561e, AbstractC10108l.m16126e0(c11561e), c11561e, c11561e, AbstractC10108l.m16126e0(c11561e)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2477j1 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        Integer num = null;
        Integer num2 = null;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                i9 = mo15789a.mo16096w(serialDescriptor, 0);
                i8 |= 1;
            } else if (mo18536n == 1) {
                num = (Integer) mo15789a.mo16093q(serialDescriptor, 1, C11561E.f49173a, num);
                i8 |= 2;
            } else if (mo18536n == 2) {
                i10 = mo15789a.mo16096w(serialDescriptor, 2);
                i8 |= 4;
            } else if (mo18536n == 3) {
                i11 = mo15789a.mo16096w(serialDescriptor, 3);
                i8 |= 8;
            } else {
                if (mo18536n != 4) {
                    throw new C10809e(mo18536n);
                }
                num2 = (Integer) mo15789a.mo16093q(serialDescriptor, 4, C11561E.f49173a, num2);
                i8 |= 16;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2477j1(i8, i9, num, i10, i11, num2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2477j1 c2477j1) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2477j1, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16158r(0, c2477j1.f8957a, serialDescriptor);
        C11561E c11561e = C11561E.f49173a;
        mo15800a.mo16150F(serialDescriptor, 1, c11561e, c2477j1.f8958b);
        mo15800a.mo16158r(2, c2477j1.f8959c, serialDescriptor);
        mo15800a.mo16158r(3, c2477j1.f8960d, serialDescriptor);
        mo15800a.mo16150F(serialDescriptor, 4, c11561e, c2477j1.f8961e);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
