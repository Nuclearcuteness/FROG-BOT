package p437y4;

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

/* renamed from: y4.G1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C12135G1 implements InterfaceC11625z {
    public static final int $stable;
    public static final C12135G1 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C12135G1 c12135g1 = new C12135G1();
        INSTANCE = c12135g1;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.ProviderSpeed.Stats", c12135g1, 3);
        c11574s.m18855m("resolveMs", false);
        c11574s.m18855m("success", false);
        c11574s.m18855m("samples", false);
        descriptor = c11574s;
    }

    private C12135G1() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11616r c11616r = C11616r.f49266a;
        return new KSerializer[]{c11616r, c11616r, C11561E.f49173a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final C12141I1 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        double d8 = 0.0d;
        double d9 = 0.0d;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                d8 = mo15789a.mo16094s(serialDescriptor, 0);
                i8 |= 1;
            } else if (mo18536n == 1) {
                d9 = mo15789a.mo16094s(serialDescriptor, 1);
                i8 |= 2;
            } else {
                if (mo18536n != 2) {
                    throw new C10809e(mo18536n);
                }
                i9 = mo15789a.mo16096w(serialDescriptor, 2);
                i8 |= 4;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C12141I1(d8, d9, i8, i9);
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C12141I1 c12141i1) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c12141i1, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16160v(serialDescriptor, 0, c12141i1.f51213a);
        mo15800a.mo16160v(serialDescriptor, 1, c12141i1.f51214b);
        mo15800a.mo16158r(2, c12141i1.f51215c, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }
}
