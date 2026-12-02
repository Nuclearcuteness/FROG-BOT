package p446z4;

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

/* renamed from: z4.T */
/* loaded from: classes3.dex */
public final /* synthetic */ class C12423T implements InterfaceC11625z {
    public static final int $stable;
    public static final C12423T INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C12423T c12423t = new C12423T();
        INSTANCE = c12423t;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.auth.SimklPendingAuth", c12423t, 2);
        c11574s.m18855m("state", false);
        c11574s.m18855m("verifier", false);
        descriptor = c11574s;
    }

    private C12423T() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11589d0, c11589d0};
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
    public final C12425V deserialize(Decoder decoder) {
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
        return new C12425V(str, i8, str2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C12425V c12425v) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c12425v, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 0, c12425v.f52414a);
        mo15800a.mo16149E(serialDescriptor, 1, c12425v.f52415b);
        mo15800a.mo16153b(serialDescriptor);
    }
}
