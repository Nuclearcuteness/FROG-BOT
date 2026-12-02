package p057G4;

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
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.C11594g;
import p414v7.InterfaceC11625z;

/* renamed from: G4.b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1271b0 implements InterfaceC11625z {
    public static final int $stable;
    public static final C1271b0 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C1271b0 c1271b0 = new C1271b0();
        INSTANCE = c1271b0;
        $stable = 8;
        C11574S c11574s = new C11574S("result", c1271b0, 2);
        c11574s.m18855m("ok", false);
        c11574s.m18855m("error", true);
        descriptor = c11574s;
    }

    private C1271b0() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{C11594g.f49231a, AbstractC10108l.m16126e0(C11589d0.f49223a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C1275d0 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        boolean z8 = true;
        int i8 = 0;
        boolean z9 = false;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                z9 = mo15789a.mo16088f(serialDescriptor, 0);
                i8 |= 1;
            } else {
                if (mo18536n != 1) {
                    throw new C10809e(mo18536n);
                }
                str = (String) mo15789a.mo16093q(serialDescriptor, 1, C11589d0.f49223a, str);
                i8 |= 2;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C1275d0(i8, str, z9);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C1275d0 c1275d0) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c1275d0, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16148C(serialDescriptor, 0, c1275d0.f4396a);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 1);
        String str = c1275d0.f4397b;
        if (mo16156n || str != null) {
            mo15800a.mo16150F(serialDescriptor, 1, C11589d0.f49223a, str);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
