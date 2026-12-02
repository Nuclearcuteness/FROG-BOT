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
import p414v7.C11561E;
import p414v7.C11574S;
import p414v7.InterfaceC11625z;

/* renamed from: K4.f8 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2428f8 implements InterfaceC11625z {
    public static final int $stable;
    public static final C2428f8 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2428f8 c2428f8 = new C2428f8();
        INSTANCE = c2428f8;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.KonohaMappingResponse", c2428f8, 1);
        c11574s.m18855m("anilist_id", false);
        descriptor = c11574s;
    }

    private C2428f8() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{C11561E.f49173a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2456h8 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else {
                if (mo18536n != 0) {
                    throw new C10809e(mo18536n);
                }
                i9 = mo15789a.mo16096w(serialDescriptor, 0);
                i8 = 1;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2456h8(i8, i9);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2456h8 c2456h8) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2456h8, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16158r(0, c2456h8.f8898a, serialDescriptor);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
