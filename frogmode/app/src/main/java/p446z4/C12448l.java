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
import p414v7.C11567K;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: z4.l */
/* loaded from: classes3.dex */
public final /* synthetic */ class C12448l implements InterfaceC11625z {
    public static final int $stable;
    public static final C12448l INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C12448l c12448l = new C12448l();
        INSTANCE = c12448l;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.auth.MalTokenResponse", c12448l, 3);
        c11574s.m18855m("access_token", false);
        c11574s.m18855m("refresh_token", false);
        c11574s.m18855m("expires_in", true);
        descriptor = c11574s;
    }

    private C12448l() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11589d0, c11589d0, C11567K.f49184a};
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
    public final C12450n deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        String str2 = null;
        long j8 = 0;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                str = mo15789a.mo16089i(serialDescriptor, 0);
                i8 |= 1;
            } else if (mo18536n == 1) {
                str2 = mo15789a.mo16089i(serialDescriptor, 1);
                i8 |= 2;
            } else {
                if (mo18536n != 2) {
                    throw new C10809e(mo18536n);
                }
                j8 = mo15789a.mo16091o(serialDescriptor, 2);
                i8 |= 4;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C12450n(i8, j8, str, str2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C12450n c12450n) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c12450n, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 0, c12450n.f52467a);
        mo15800a.mo16149E(serialDescriptor, 1, c12450n.f52468b);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 2);
        long j8 = c12450n.f52469c;
        if (mo16156n || j8 != 3600) {
            mo15800a.mo16147B(serialDescriptor, 2, j8);
        }
        mo15800a.mo16153b(serialDescriptor);
    }
}
