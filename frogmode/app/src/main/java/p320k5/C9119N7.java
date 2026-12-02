package p320k5;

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
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: k5.N7 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9119N7 implements InterfaceC11625z {
    public static final int $stable;
    public static final C9119N7 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C9119N7 c9119n7 = new C9119N7();
        INSTANCE = c9119n7;
        $stable = 8;
        C11574S c11574s = new C11574S("com.frogmode.skeleton.SavedSong", c9119n7, 4);
        c11574s.m18855m("source", false);
        c11574s.m18855m("index", false);
        c11574s.m18855m("title", false);
        c11574s.m18855m("artist", false);
        descriptor = c11574s;
    }

    private C9119N7() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{C9114N2.INSTANCE, C11561E.f49173a, c11589d0, c11589d0};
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
    public final C9137P7 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        C9132P2 c9132p2 = null;
        String str = null;
        String str2 = null;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                c9132p2 = (C9132P2) mo15789a.mo16095u(serialDescriptor, 0, C9114N2.INSTANCE, c9132p2);
                i8 |= 1;
            } else if (mo18536n == 1) {
                i9 = mo15789a.mo16096w(serialDescriptor, 1);
                i8 |= 2;
            } else if (mo18536n == 2) {
                str = mo15789a.mo16089i(serialDescriptor, 2);
                i8 |= 4;
            } else {
                if (mo18536n != 3) {
                    throw new C10809e(mo18536n);
                }
                str2 = mo15789a.mo16089i(serialDescriptor, 3);
                i8 |= 8;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C9137P7(i8, c9132p2, i9, str, str2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C9137P7 c9137p7) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c9137p7, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16154i(serialDescriptor, 0, C9114N2.INSTANCE, c9137p7.f38384a);
        mo15800a.mo16158r(1, c9137p7.f38385b, serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 2, c9137p7.f38386c);
        mo15800a.mo16149E(serialDescriptor, 3, c9137p7.f38387d);
        mo15800a.mo16153b(serialDescriptor);
    }
}
