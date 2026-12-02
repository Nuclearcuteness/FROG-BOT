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
import p414v7.C11561E;
import p414v7.C11567K;
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: z4.M */
/* loaded from: classes3.dex */
public final /* synthetic */ class C12417M implements InterfaceC11625z {
    public static final int $stable;
    public static final C12417M INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C12417M c12417m = new C12417M();
        INSTANCE = c12417m;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.auth.SimklDeviceResponse", c12417m, 6);
        c11574s.m18855m("device_code", false);
        c11574s.m18855m("user_code", false);
        c11574s.m18855m("verification_uri", true);
        c11574s.m18855m("verification_uri_complete", true);
        c11574s.m18855m("expires_in", true);
        c11574s.m18855m("interval", true);
        descriptor = c11574s;
    }

    private C12417M() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{c11589d0, c11589d0, c11589d0, AbstractC10108l.m16126e0(c11589d0), C11567K.f49184a, C11561E.f49173a};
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
    public final C12419O deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        long j8 = 0;
        boolean z8 = true;
        int i8 = 0;
        int i9 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            switch (mo18536n) {
                case -1:
                    z8 = false;
                    break;
                case 0:
                    str = mo15789a.mo16089i(serialDescriptor, 0);
                    i8 |= 1;
                    break;
                case 1:
                    str2 = mo15789a.mo16089i(serialDescriptor, 1);
                    i8 |= 2;
                    break;
                case 2:
                    str3 = mo15789a.mo16089i(serialDescriptor, 2);
                    i8 |= 4;
                    break;
                case 3:
                    str4 = (String) mo15789a.mo16093q(serialDescriptor, 3, C11589d0.f49223a, str4);
                    i8 |= 8;
                    break;
                case 4:
                    j8 = mo15789a.mo16091o(serialDescriptor, 4);
                    i8 |= 16;
                    break;
                case 5:
                    i9 = mo15789a.mo16096w(serialDescriptor, 5);
                    i8 |= 32;
                    break;
                default:
                    throw new C10809e(mo18536n);
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C12419O(i8, str, str2, str3, str4, j8, i9);
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C12419O c12419o) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c12419o, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        mo15800a.mo16149E(serialDescriptor, 0, c12419o.f52407a);
        mo15800a.mo16149E(serialDescriptor, 1, c12419o.f52408b);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 2);
        String str = c12419o.f52409c;
        if (mo16156n || !AbstractC5444k.m9023c(str, "https://simkl.com/pin")) {
            mo15800a.mo16149E(serialDescriptor, 2, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 3);
        String str2 = c12419o.f52410d;
        if (mo16156n2 || str2 != null) {
            mo15800a.mo16150F(serialDescriptor, 3, C11589d0.f49223a, str2);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 4);
        long j8 = c12419o.f52411e;
        if (mo16156n3 || j8 != 900) {
            mo15800a.mo16147B(serialDescriptor, 4, j8);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 5);
        int i8 = c12419o.f52412f;
        if (mo16156n4 || i8 != 5) {
            mo15800a.mo16158r(5, i8, serialDescriptor);
        }
        mo15800a.mo16153b(serialDescriptor);
    }
}
