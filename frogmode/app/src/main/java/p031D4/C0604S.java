package p031D4;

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

/* renamed from: D4.S */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0604S implements InterfaceC11625z {
    public static final int $stable;
    public static final C0604S INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C0604S c0604s = new C0604S();
        INSTANCE = c0604s;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.discord.DiscordTokens", c0604s, 3);
        c11574s.m18855m("accessToken", false);
        c11574s.m18855m("refreshToken", false);
        c11574s.m18855m("expiresAtMs", false);
        descriptor = c11574s;
    }

    private C0604S() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11589d0, AbstractC10108l.m16126e0(c11589d0), C11567K.f49184a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C0606U deserialize(Decoder decoder) {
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
                str2 = (String) mo15789a.mo16093q(serialDescriptor, 1, C11589d0.f49223a, str2);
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
        return new C0606U(i8, j8, str, str2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C0606U c0606u) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c0606u, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 0, c0606u.f2153a);
        mo15800a.mo16150F(serialDescriptor, 1, C11589d0.f49223a, c0606u.f2154b);
        mo15800a.mo16147B(serialDescriptor, 2, c0606u.f2155c);
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
