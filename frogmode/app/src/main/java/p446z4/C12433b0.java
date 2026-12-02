package p446z4;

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
import p414v7.C11567K;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: z4.b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C12433b0 implements InterfaceC11625z {
    public static final int $stable;
    public static final C12433b0 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C12433b0 c12433b0 = new C12433b0();
        INSTANCE = c12433b0;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.auth.SimklTokenResponse", c12433b0, 4);
        c11574s.m18855m("access_token", false);
        c11574s.m18855m("refresh_token", false);
        c11574s.m18855m("expires_in", true);
        c11574s.m18855m("scope", true);
        descriptor = c11574s;
    }

    private C12433b0() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11589d0, c11589d0, C11567K.f49184a, AbstractC10108l.m16126e0(c11589d0)};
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
    public final C12437d0 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        String str2 = null;
        String str3 = null;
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
            } else if (mo18536n == 2) {
                j8 = mo15789a.mo16091o(serialDescriptor, 2);
                i8 |= 4;
            } else {
                if (mo18536n != 3) {
                    throw new C10809e(mo18536n);
                }
                str3 = (String) mo15789a.mo16093q(serialDescriptor, 3, C11589d0.f49223a, str3);
                i8 |= 8;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C12437d0(i8, str, str2, j8, str3);
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C12437d0 c12437d0) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c12437d0, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 0, c12437d0.f52432a);
        mo15800a.mo16149E(serialDescriptor, 1, c12437d0.f52433b);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 2);
        long j8 = c12437d0.f52434c;
        if (mo16156n || j8 != 604800) {
            mo15800a.mo16147B(serialDescriptor, 2, j8);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 3);
        String str = c12437d0.f52435d;
        if (mo16156n2 || str != null) {
            mo15800a.mo16150F(serialDescriptor, 3, C11589d0.f49223a, str);
        }
        mo15800a.mo16153b(serialDescriptor);
    }
}
