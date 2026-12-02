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
import p414v7.C11574S;
import p414v7.C11589d0;
import p414v7.InterfaceC11625z;

/* renamed from: K4.Z7 */
/* loaded from: classes.dex */
public final /* synthetic */ class C2344Z7 implements InterfaceC11625z {
    public static final int $stable;
    public static final C2344Z7 INSTANCE;
    private static final SerialDescriptor descriptor;

    static {
        C2344Z7 c2344z7 = new C2344Z7();
        INSTANCE = c2344z7;
        $stable = 8;
        C11574S c11574s = new C11574S("com.anilili.data.remote.KonohaImages", c2344z7, 4);
        c11574s.m18855m("poster", true);
        c11574s.m18855m("poster_color", true);
        c11574s.m18855m("banner", true);
        c11574s.m18855m("logo", true);
        descriptor = c11574s;
    }

    private C2344Z7() {
    }

    @Override // p414v7.InterfaceC11625z
    public final KSerializer[] childSerializers() {
        C11589d0 c11589d0 = C11589d0.f49223a;
        return new KSerializer[]{AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0), AbstractC10108l.m16126e0(c11589d0)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final C2372b8 deserialize(Decoder decoder) {
        AbstractC5444k.m9028h(decoder, "decoder");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11321a mo15789a = decoder.mo15789a(serialDescriptor);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        boolean z8 = true;
        int i8 = 0;
        while (z8) {
            int mo18536n = mo15789a.mo18536n(serialDescriptor);
            if (mo18536n == -1) {
                z8 = false;
            } else if (mo18536n == 0) {
                str = (String) mo15789a.mo16093q(serialDescriptor, 0, C11589d0.f49223a, str);
                i8 |= 1;
            } else if (mo18536n == 1) {
                str2 = (String) mo15789a.mo16093q(serialDescriptor, 1, C11589d0.f49223a, str2);
                i8 |= 2;
            } else if (mo18536n == 2) {
                str3 = (String) mo15789a.mo16093q(serialDescriptor, 2, C11589d0.f49223a, str3);
                i8 |= 4;
            } else {
                if (mo18536n != 3) {
                    throw new C10809e(mo18536n);
                }
                str4 = (String) mo15789a.mo16093q(serialDescriptor, 3, C11589d0.f49223a, str4);
                i8 |= 8;
            }
        }
        mo15789a.mo16087b(serialDescriptor);
        return new C2372b8(str, i8, str2, str3, str4);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, C2372b8 c2372b8) {
        AbstractC5444k.m9028h(encoder, "encoder");
        AbstractC5444k.m9028h(c2372b8, "value");
        SerialDescriptor serialDescriptor = descriptor;
        InterfaceC11322b mo15800a = encoder.mo15800a(serialDescriptor);
        boolean mo16156n = mo15800a.mo16156n(serialDescriptor, 0);
        String str = c2372b8.f8551a;
        if (mo16156n || str != null) {
            mo15800a.mo16150F(serialDescriptor, 0, C11589d0.f49223a, str);
        }
        boolean mo16156n2 = mo15800a.mo16156n(serialDescriptor, 1);
        String str2 = c2372b8.f8552b;
        if (mo16156n2 || str2 != null) {
            mo15800a.mo16150F(serialDescriptor, 1, C11589d0.f49223a, str2);
        }
        boolean mo16156n3 = mo15800a.mo16156n(serialDescriptor, 2);
        String str3 = c2372b8.f8553c;
        if (mo16156n3 || str3 != null) {
            mo15800a.mo16150F(serialDescriptor, 2, C11589d0.f49223a, str3);
        }
        boolean mo16156n4 = mo15800a.mo16156n(serialDescriptor, 3);
        String str4 = c2372b8.f8554d;
        if (mo16156n4 || str4 != null) {
            mo15800a.mo16150F(serialDescriptor, 3, C11589d0.f49223a, str4);
        }
        mo15800a.mo16153b(serialDescriptor);
    }

    @Override // p414v7.InterfaceC11625z
    public KSerializer[] typeParametersSerializers() {
        return AbstractC11572P.f49193b;
    }
}
